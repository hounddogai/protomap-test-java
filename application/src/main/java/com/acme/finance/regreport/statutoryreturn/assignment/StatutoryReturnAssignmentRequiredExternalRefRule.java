package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnAssignmentRequiredExternalRefRule(
        String message) implements StatutoryReturnAssignmentRule {
    @Override
    public List<String> check(StatutoryReturnAssignment item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
