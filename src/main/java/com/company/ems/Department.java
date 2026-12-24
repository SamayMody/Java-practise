package com.company.ems;

import lombok.Getter;

@Getter
public enum Department {
    IT("Information Technology"),
    HR("Human Resources"),
    FINANCE("Finance"),
    MARKETING("Marketing");

    private final String displayLabel;

    Department(String displayLabel) {
        this.displayLabel = displayLabel;
    }
}
// Commenting random to just push some changes to github