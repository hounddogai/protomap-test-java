package com.acme.finance.investor.distribution.mapping;

import java.util.ArrayList;
import java.util.List;

public record StrictDistributionSummarySourceLengthRule(int maxLength) implements StrictDistributionSummaryRule {
    @Override
    public List<String> check(StrictDistributionSummary item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
