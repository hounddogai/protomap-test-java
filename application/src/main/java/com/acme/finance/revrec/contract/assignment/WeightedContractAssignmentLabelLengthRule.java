package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedContractAssignmentLabelLengthRule(int maxLength) implements WeightedContractAssignmentRule {
    @Override
    public List<String> check(WeightedContractAssignment item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
