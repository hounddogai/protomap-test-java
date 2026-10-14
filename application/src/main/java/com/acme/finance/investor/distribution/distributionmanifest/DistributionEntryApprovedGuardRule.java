package com.acme.finance.investor.distribution.distributionmanifest;

import java.util.ArrayList;
import java.util.List;

public record DistributionEntryApprovedGuardRule(int limit) implements DistributionEntryRule {
    @Override
    public List<String> check(DistributionEntry item) {
        if (item.isApproved() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while approved", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
