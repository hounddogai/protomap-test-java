package com.acme.finance.investor.capitalcall.window;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAssignmentNameLengthRule(int maxLength) implements CapitalCallAssignmentRule {
    @Override
    public List<String> check(CapitalCallAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
