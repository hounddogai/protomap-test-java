package com.acme.finance.regreport.filing.ledger;

import java.util.ArrayList;
import java.util.List;

public record ManualFilingMetricTitleLengthRule(int maxLength) implements ManualFilingMetricRule {
    @Override
    public List<String> check(ManualFilingMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
