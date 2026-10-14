package com.acme.finance.taxops.provision.request;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAssignmentCodeLengthRule(int maxLength) implements RollingProvisionAssignmentRule {
    @Override
    public List<String> check(RollingProvisionAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
