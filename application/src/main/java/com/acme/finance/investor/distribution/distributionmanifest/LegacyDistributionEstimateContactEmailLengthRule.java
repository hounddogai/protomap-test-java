package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionEstimateContactEmailLengthRule(
        int maxLength) implements LegacyDistributionEstimateRule {
    @Override
    public List<String> check(LegacyDistributionEstimate item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
