package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record LegacyDistributionEstimateCodeLengthRule(int maxLength) implements LegacyDistributionEstimateRule {
    @Override
    public List<String> check(LegacyDistributionEstimate item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
