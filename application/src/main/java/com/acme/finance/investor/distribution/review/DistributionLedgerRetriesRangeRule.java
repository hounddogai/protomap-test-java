package com.acme.finance.investor.distribution.review;

import java.util.ArrayList;
import java.util.List;

public record DistributionLedgerRetriesRangeRule(int min, int max) implements DistributionLedgerRule {
    @Override
    public List<String> check(DistributionLedger item) {
        int value = item.getRetries();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("retries %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
