package com.acme.finance.investor.distribution.rollup;

import java.util.ArrayList;
import java.util.List;

public record DistributionRollupSourceLengthRule(int maxLength) implements DistributionRollupRule {
    @Override
    public List<String> check(DistributionRollup item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
