package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedContractAssignmentRequiredLocaleRule(String message) implements WeightedContractAssignmentRule {
    @Override
    public List<String> check(WeightedContractAssignment item) {
        if ("".equals(item.getLocale().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
