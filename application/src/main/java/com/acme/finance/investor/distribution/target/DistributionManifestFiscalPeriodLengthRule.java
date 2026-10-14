package com.acme.finance.investor.distribution.target;

import java.util.ArrayList;
import java.util.List;

public record DistributionManifestFiscalPeriodLengthRule(int maxLength) implements DistributionManifestRule {
    @Override
    public List<String> check(DistributionManifest item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
