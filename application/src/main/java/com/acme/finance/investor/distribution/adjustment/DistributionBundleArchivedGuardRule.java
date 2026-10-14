package com.acme.finance.investor.distribution.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DistributionBundleArchivedGuardRule(double limit) implements DistributionBundleRule {
    @Override
    public List<String> check(DistributionBundle item) {
        if (item.isArchived() && item.getRate() > limit) {
            return new ArrayList<>(List.of(String.format("rate %s exceeds %s while archived", item.getRate(), limit)));
        }
        return new ArrayList<>();
    }
}
