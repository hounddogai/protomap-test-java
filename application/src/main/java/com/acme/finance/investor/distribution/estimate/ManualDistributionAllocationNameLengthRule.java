package com.acme.finance.investor.distribution.estimate;

import java.util.ArrayList;
import java.util.List;

public record ManualDistributionAllocationNameLengthRule(int maxLength) implements ManualDistributionAllocationRule {
    @Override
    public List<String> check(ManualDistributionAllocation item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
