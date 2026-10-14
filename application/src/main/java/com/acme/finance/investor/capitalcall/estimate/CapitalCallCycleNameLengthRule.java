package com.acme.finance.investor.capitalcall.estimate;

import java.util.ArrayList;
import java.util.List;

public record CapitalCallCycleNameLengthRule(int maxLength) implements CapitalCallCycleRule {
    @Override
    public List<String> check(CapitalCallCycle item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
