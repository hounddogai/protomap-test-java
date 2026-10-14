package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationMetricTitleLengthRule(int maxLength) implements RegionalAllocationMetricRule {
    @Override
    public List<String> check(RegionalAllocationMetric item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
