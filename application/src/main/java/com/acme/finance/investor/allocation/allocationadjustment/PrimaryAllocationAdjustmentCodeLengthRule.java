package com.acme.finance.investor.allocation.allocationadjustment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryAllocationAdjustmentCodeLengthRule(int maxLength) implements PrimaryAllocationAdjustmentRule {
    @Override
    public List<String> check(PrimaryAllocationAdjustment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
