package com.example.h2jdbc.repo;

import com.example.h2jdbc.model.Alien;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

@Repository
public class AlienRepo {

    private JdbcTemplate jdbcTemplate;

    public JdbcTemplate getJdbcTemplate() {
        return jdbcTemplate;
    }

    @Autowired
    public void setJdbcTemplate(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
    }

    public void save(Alien a){
        String sql = "insert into alien(id,name,tech) values(?,?,?)";
        int row = jdbcTemplate.update(sql, a.getId(), a.getName(), a.getTech());
        System.out.println("Rows inserted: " + row);
    }

    public List<Alien> findAll(){
        String sql = "select * from alien";
        RowMapper<Alien> row = (rs,rowNum) ->{
                Alien a = new Alien();
                a.setId(rs.getInt(1));
                a.setName(rs.getString(2));
                a.setTech(rs.getString(3));
                return a;
            };
        return jdbcTemplate.query(sql, row);
    }
}
