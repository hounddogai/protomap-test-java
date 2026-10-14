package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionEstimateRequiredContactEmailRule(
        String message) implements LegacyDistributionEstimateRule {
    @Override
    public List<String> check(LegacyDistributionEstimate item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
