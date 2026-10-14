package com.acme.finance.leasing.renewal.proposal;

import java.util.ArrayList;
import java.util.List;

public record RenewalSegmentApprovedGuardRule(double limit) implements RenewalSegmentRule {
    @Override
    public List<String> check(RenewalSegment item) {
        if (item.isApproved() && item.getThreshold() > limit) {
            return new ArrayList<>(List.of(
                    String.format("threshold %s exceeds %s while approved", item.getThreshold(), limit)));
        }
        return new ArrayList<>();
    }
}
