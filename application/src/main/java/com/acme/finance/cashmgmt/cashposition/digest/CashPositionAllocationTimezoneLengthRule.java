package com.acme.finance.cashmgmt.cashposition.digest;

import java.util.ArrayList;
import java.util.List;

public record CashPositionAllocationTimezoneLengthRule(int maxLength) implements CashPositionAllocationRule {
    @Override
    public List<String> check(CashPositionAllocation item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
