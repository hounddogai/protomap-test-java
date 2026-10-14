package com.acme.finance.investor.capitalcall.cycle;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallAllocationLabelLengthRule(int maxLength) implements CapitalCallAllocationRule {
    @Override
    public List<String> check(CapitalCallAllocation item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
