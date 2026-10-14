package com.acme.finance.investor.commitment.allocation;

import java.util.ArrayList;
import java.util.List;

public record CommitmentAllocationLabelLengthRule(int maxLength) implements CommitmentAllocationRule {
    @Override
    public List<String> check(CommitmentAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
