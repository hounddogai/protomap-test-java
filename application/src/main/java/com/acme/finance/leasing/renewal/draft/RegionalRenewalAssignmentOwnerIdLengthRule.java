package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public record RegionalRenewalAssignmentOwnerIdLengthRule(int maxLength) implements RegionalRenewalAssignmentRule {
    @Override
    public List<String> check(RegionalRenewalAssignment item) {
        int size = item.getOwnerId().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("owner id is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
