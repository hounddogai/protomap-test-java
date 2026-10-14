package com.acme.finance.investor.allocation.allocationassignment;

import java.util.ArrayList;
import java.util.List;

public record GlobalAllocationEntrySourceLengthRule(int maxLength) implements GlobalAllocationEntryRule {
    @Override
    public List<String> check(GlobalAllocationEntry item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
