package com.acme.finance.investor.distribution.assignment;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionTargetLabelLengthRule(int maxLength) implements PrimaryDistributionTargetRule {
    @Override
    public List<String> check(PrimaryDistributionTarget item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
