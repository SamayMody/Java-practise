package com.company.ems;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.HashSet;
import java.util.Set;

@Getter
@Setter
@ToString
@AllArgsConstructor
public class Employee {
    private int id;
    private String name;
    private String email;
    private Department department;
    private Set<String> skills;

    public void trimName() {
        name = name == null ? null : name.trim();
    }

    public boolean hasCompanyEmail() {
        return email != null && email.endsWith("@company.com");
    }

    public String getUppercaseName() {
        return name == null ? "" : name.toUpperCase();
    }

    public static Set<String> skills(String... values) {
        return new HashSet<>(Set.of(values));
    }
}
