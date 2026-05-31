import tkinter as tk
import time
from collections import deque

# Graph Data
vertices = ["A","B","C","D","E"]
edges = [
    (0,1),(0,2),(1,2),(1,3),(2,3),(2,4),(3,4)
]

positions = {0:(100,150),1:(250,50),2:(250,250),3:(400,150),4:(550,150)}

# Tkinter setup
root = tk.Tk()
root.title("Graph Traversal Animation (Enhanced)")
root.geometry("800x550")

title = tk.Label(root,text="Graph Traversal Animation (BFS/DFS)",font=("Arial",16))
title.pack(pady=10)

status = tk.Label(root,text="Press BFS or DFS to start",font=("Arial",12),wraplength=750,justify="left")
status.pack(pady=5)

canvas = tk.Canvas(root,width=750,height=350,bg="white")
canvas.pack(pady=10)

# Draw vertices as rectangles
vertex_shapes = {}
for i, v in enumerate(vertices):
    x,y = positions[i]
    rect = canvas.create_rectangle(x-20,y-20,x+20,y+20,fill="lightblue")
    canvas.create_text(x,y,text=v,font=("Arial",12,"bold"))
    vertex_shapes[i] = rect

# Draw edges
edge_lines = []
for u,v in edges:
    x1,y1 = positions[u]
    x2,y2 = positions[v]
    line = canvas.create_line(x1,y1,x2,y2,width=2)
    mx,my = (x1+x2)//2,(y1+y2)//2
    canvas.create_text(mx,my-10,text=str(u)+"-"+str(v),font=("Arial",10,"bold"))
    edge_lines.append((line,u,v))

# Build adjacency list
adj = {i:[] for i in range(len(vertices))}
for u,v in edges:
    adj[u].append(v)
    adj[v].append(u)  # undirected

def reset_graph():
    for rect in vertex_shapes.values():
        canvas.itemconfig(rect, fill="lightblue")
    for line,_,_, in edge_lines:
        canvas.itemconfig(line, fill="black", width=2)
    root.update()

# BFS animation
def animate_bfs(start):
    reset_graph()
    visited = [False]*len(vertices)
    queue = deque()
    queue.append(start)
    visited[start] = True
    status.config(text=f"Starting BFS from {vertices[start]}")
    root.update()
    time.sleep(1)

    while queue:
        node = queue.popleft()
        canvas.itemconfig(vertex_shapes[node], fill="green")
        status.config(text=f"Visiting vertex {vertices[node]}\nQueue: {[vertices[i] for i in queue]}")
        root.update()
        time.sleep(1.2)

        for neighbor in adj[node]:
            # Animate edge traversal
            for line,u,v in edge_lines:
                if (u==node and v==neighbor) or (u==neighbor and v==node):
                    canvas.itemconfig(line, fill="orange", width=3)
                    root.update()
                    time.sleep(0.5)
                    break

            if not visited[neighbor]:
                visited[neighbor] = True
                queue.append(neighbor)
                status.config(text=f"Vertex {vertices[neighbor]} added to queue")
                root.update()
                time.sleep(0.7)

            # Reset edge color after traversal
            canvas.itemconfig(line, fill="black", width=2)
            root.update()

    status.config(text="BFS traversal complete!")

# DFS animation
def animate_dfs(start):
    reset_graph()
    visited = [False]*len(vertices)
    stack = [start]
    status.config(text=f"Starting DFS from {vertices[start]}")
    root.update()
    time.sleep(1)

    while stack:
        node = stack.pop()
        if not visited[node]:
            visited[node] = True
            canvas.itemconfig(vertex_shapes[node], fill="green")
            status.config(text=f"Visiting vertex {vertices[node]}\nStack: {[vertices[i] for i in stack]}")
            root.update()
            time.sleep(1.2)

            for neighbor in reversed(adj[node]):
                # Animate edge traversal
                for line,u,v in edge_lines:
                    if (u==node and v==neighbor) or (u==neighbor and v==node):
                        canvas.itemconfig(line, fill="orange", width=3)
                        root.update()
                        time.sleep(0.5)
                        break
                if not visited[neighbor]:
                    stack.append(neighbor)
                    status.config(text=f"Vertex {vertices[neighbor]} added to stack")
                    root.update()
                    time.sleep(0.7)
                canvas.itemconfig(line, fill="black", width=2)
                root.update()

    status.config(text="DFS traversal complete!")

# Buttons
bfs_btn = tk.Button(root,text="Start BFS",command=lambda: animate_bfs(0),font=("Arial",12))
bfs_btn.pack(side="left", padx=50, pady=10)

dfs_btn = tk.Button(root,text="Start DFS",command=lambda: animate_dfs(0),font=("Arial",12))
dfs_btn.pack(side="right", padx=50, pady=10)

root.mainloop()