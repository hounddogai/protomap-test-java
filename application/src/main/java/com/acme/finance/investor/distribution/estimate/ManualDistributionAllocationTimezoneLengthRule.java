package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.List;

public record ManualDistributionAllocationTimezoneLengthRule(
        int maxLength) implements ManualDistributionAllocationRule {
    @Override
    public List<String> check(ManualDistributionAllocation item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
