package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;

public record LenientCommitmentBundleVisibleGuardRule(int limit) implements LenientCommitmentBundleRule {
    @Override
    public List<String> check(LenientCommitmentBundle item) {
        if (item.isVisible() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while visible", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
