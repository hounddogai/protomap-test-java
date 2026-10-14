package com.acme.finance.regreport.filing.score;

import java.util.ArrayList;
import java.util.List;

public record FilingAssignmentOwnerIdLengthRule(int maxLength) implements FilingAssignmentRule {
    @Override
    public List<String> check(FilingAssignment item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
