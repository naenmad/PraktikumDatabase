package dao;

import model.Task;
import util.DatabaseConnection;
import java.sql.*;
import java.util.*;

public class TaskDAO {
    
    // Create - Tambah task baru
    public boolean createTask(Task task) {
        String sql = "INSERT INTO tasks (title, description, deadline, status, user_id) VALUES (?, ?, ?, ?, ?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setDate(3, new java.sql.Date(task.getDeadline().getTime()));
            ps.setString(4, task.getStatus());
            ps.setInt(5, task.getUserId());
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error creating task: " + e.getMessage());
            return false;
        }
    }
    
    // Read - Ambil semua task berdasarkan user ID
    public List<Task> getTasksByUserId(int userId) {
        List<Task> tasks = new ArrayList<>();
        String sql = "SELECT * FROM tasks WHERE user_id = ? ORDER BY deadline ASC";
        
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, userId);
            ResultSet rs = ps.executeQuery();
            
            while (rs.next()) {
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setDeadline(rs.getDate("deadline"));
                task.setStatus(rs.getString("status"));
                task.setUserId(rs.getInt("user_id"));
                tasks.add(task);
            }
        } catch (Exception e) {
            System.out.println("Error getting tasks: " + e.getMessage());
        }
        return tasks;
    }
    
    // Read - Ambil task berdasarkan ID
    public Task getTaskById(int taskId) {
        String sql = "SELECT * FROM tasks WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, taskId);
            ResultSet rs = ps.executeQuery();
            
            if (rs.next()) {
                Task task = new Task();
                task.setId(rs.getInt("id"));
                task.setTitle(rs.getString("title"));
                task.setDescription(rs.getString("description"));
                task.setDeadline(rs.getDate("deadline"));
                task.setStatus(rs.getString("status"));
                task.setUserId(rs.getInt("user_id"));
                return task;
            }
        } catch (Exception e) {
            System.out.println("Error getting task by ID: " + e.getMessage());
        }
        return null;
    }
    
    // Update - Update task yang sudah ada
    public boolean updateTask(Task task) {
        String sql = "UPDATE tasks SET title = ?, description = ?, deadline = ?, status = ? WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setString(1, task.getTitle());
            ps.setString(2, task.getDescription());
            ps.setDate(3, new java.sql.Date(task.getDeadline().getTime()));
            ps.setString(4, task.getStatus());
            ps.setInt(5, task.getId());
            
            int result = ps.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error updating task: " + e.getMessage());
            return false;
        }
    }
    
    // Delete - Hapus task
    public boolean deleteTask(int taskId) {
        String sql = "DELETE FROM tasks WHERE id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            
            ps.setInt(1, taskId);
            int result = ps.executeUpdate();
            return result > 0;
        } catch (Exception e) {
            System.out.println("Error deleting task: " + e.getMessage());
            return false;
        }
    }
}
