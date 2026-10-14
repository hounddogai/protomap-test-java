package com.acme.finance.closeops.accrual.draft;

import java.util.ArrayList;
import java.util.List;

public record AccrualMetricTitleLengthRule(int maxLength) implements AccrualMetricRule {
    @Override
    public List<String> check(AccrualMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
