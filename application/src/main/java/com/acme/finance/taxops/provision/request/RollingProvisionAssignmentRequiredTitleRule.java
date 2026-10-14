package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAssignmentRequiredTitleRule(String message) implements RollingProvisionAssignmentRule {
    @Override
    public List<String> check(RollingProvisionAssignment item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
