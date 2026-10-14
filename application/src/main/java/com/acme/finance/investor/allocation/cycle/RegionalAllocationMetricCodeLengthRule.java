package com.acme.finance.investor.allocation.cycle;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationMetricCodeLengthRule(int maxLength) implements RegionalAllocationMetricRule {
    @Override
    public List<String> check(RegionalAllocationMetric item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
