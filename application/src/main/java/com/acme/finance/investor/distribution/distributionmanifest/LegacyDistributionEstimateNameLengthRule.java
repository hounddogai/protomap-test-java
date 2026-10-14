package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionEstimateNameLengthRule(int maxLength) implements LegacyDistributionEstimateRule {
    @Override
    public List<String> check(LegacyDistributionEstimate item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
