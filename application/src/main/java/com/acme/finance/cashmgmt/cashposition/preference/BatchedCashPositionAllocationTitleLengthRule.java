package com.acme.finance.cashmgmt.cashposition.preference;

import java.util.ArrayList;
import java.util.List;

public record BatchedCashPositionAllocationTitleLengthRule(int maxLength) implements BatchedCashPositionAllocationRule {
    @Override
    public List<String> check(BatchedCashPositionAllocation item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
