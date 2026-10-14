package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record GlobalDistributionProfileLabelLengthRule(int maxLength) implements GlobalDistributionProfileRule {
    @Override
    public List<String> check(GlobalDistributionProfile item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
