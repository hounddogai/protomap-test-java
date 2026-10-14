package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationAdjustmentNameLengthRule(int maxLength) implements PrimaryAllocationAdjustmentRule {
    @Override
    public List<String> check(PrimaryAllocationAdjustment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
