package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;

public record WeightedContractAssignmentLocaleLengthRule(int maxLength) implements WeightedContractAssignmentRule {
    @Override
    public List<String> check(WeightedContractAssignment item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
