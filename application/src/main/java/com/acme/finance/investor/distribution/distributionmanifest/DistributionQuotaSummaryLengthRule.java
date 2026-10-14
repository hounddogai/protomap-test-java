package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionQuotaSummaryLengthRule(int maxLength) implements DistributionQuotaRule {
    @Override
    public List<String> check(DistributionQuota item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
