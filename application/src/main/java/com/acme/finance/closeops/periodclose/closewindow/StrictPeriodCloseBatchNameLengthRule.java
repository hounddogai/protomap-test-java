package com.acme.finance.closeops.periodclose.closewindow;

import java.util.ArrayList;
import java.util.List;

public record StrictPeriodCloseBatchNameLengthRule(int maxLength) implements StrictPeriodCloseBatchRule {
    @Override
    public List<String> check(StrictPeriodCloseBatch item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
