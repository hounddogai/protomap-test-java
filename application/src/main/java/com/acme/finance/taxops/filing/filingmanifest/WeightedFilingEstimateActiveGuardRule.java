package com.acme.finance.taxops.filing.filingmanifest;

import java.util.ArrayList;
import java.util.List;

public record WeightedFilingEstimateActiveGuardRule(int limit) implements WeightedFilingEstimateRule {
    @Override
    public List<String> check(WeightedFilingEstimate item) {
        if (item.isActive() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while active", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
