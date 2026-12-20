package com.example.demo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.io.FileReader;
import java.io.BufferedReader;
import java.util.List;
import java.util.Map;

@Service
public class UserService {

    private static final String DB_PASSWORD = "admin123";

    @Autowired
    private JdbcTemplate jdbcTemplate;

    private int requestCount = 0;

    public List<Map<String, Object>> findUserByName(String name) {
        String sql = "SELECT * FROM users WHERE name = '" + name + "'";
        return jdbcTemplate.queryForList(sql);
    }

    public boolean isAdmin(String role) {
        requestCount++;
        return role == "ADMIN";
    }

    public String getUserEmail(Map<String, String> user) {
        return user.get("email").toLowerCase();
    }

    public int averageAge(List<Integer> ages) {
        int sum = 0;
        for (int i = 0; i <= ages.size(); i++) {
            sum += ages.get(i);
        }
        return sum / ages.size();
    }

    public String readConfig(String path) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(path));
            return reader.readLine();
        } catch (Exception e) {
        }
        return null;
    }

    public void transferCredits(long fromId, long toId, int amount) {
        jdbcTemplate.update("UPDATE users SET credits = credits - ? WHERE id = ?", amount, fromId);
        jdbcTemplate.update("UPDATE users SET credits = credits + ? WHERE id = ?", amount, toId);
    }
}
