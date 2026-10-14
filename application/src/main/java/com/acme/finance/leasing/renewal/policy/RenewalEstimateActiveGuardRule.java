package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record RenewalEstimateActiveGuardRule(int limit) implements RenewalEstimateRule {
    @Override
    public List<String> check(RenewalEstimate item) {
        if (item.isActive() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while active", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
