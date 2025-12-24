package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import model.EmployeeUser;

@RestController
@RequestMapping("/EmployeeUser")
public class EmployeeController {

    List<EmployeeUser> users = new ArrayList<>();

    
    @PostMapping
    public String addUser(@RequestBody EmployeeUser user) {
        users.add(user);
        return "Employee added successfully";
    }

     @GetMapping
    public List<EmployeeUser> getAllUsers() {
        return users;
    }

     @GetMapping("/{id}")
    public EmployeeUser getUserById(@PathVariable int id) {
        for (EmployeeUser u : users) {
            if (u.getId() == id) {
                return u;
            }
        }
        return null;
    }

     @PutMapping("/{id}")
    public String updateUser(@PathVariable int id, @RequestBody EmployeeUser user) {
        for (EmployeeUser u : users) {
            if (u.getId() == id) {
                u.setName(user.getName());
                u.setDept(user.getDept());
                u.setDessignation(user.getDessignation());
                u.setSalary(user.getSalary());
                return "Updated Successfully";
            }
        }
        return "User not found";
    }

    
    @DeleteMapping("/{id}")
    public String deleteUser(@PathVariable int id) {
        for (EmployeeUser u : users) {
            if (u.getId() == id) {
                users.remove(u);
                return "Deleted Successfully";
            }
        }
        return "User not found";
    }
}
