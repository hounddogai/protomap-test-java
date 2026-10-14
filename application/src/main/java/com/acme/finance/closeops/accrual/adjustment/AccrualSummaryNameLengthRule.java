package com.acme.finance.closeops.accrual.adjustment;

import java.util.ArrayList;
import java.util.List;

public record AccrualSummaryNameLengthRule(int maxLength) implements AccrualSummaryRule {
    @Override
    public List<String> check(AccrualSummary item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
