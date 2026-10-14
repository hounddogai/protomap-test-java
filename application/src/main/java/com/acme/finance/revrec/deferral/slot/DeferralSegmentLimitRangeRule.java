package com.acme.finance.revrec.deferral.slot;

import java.util.ArrayList;
import java.util.List;

public record DeferralSegmentLimitRangeRule(int min, int max) implements DeferralSegmentRule {
    @Override
    public List<String> check(DeferralSegment item) {
        int value = item.getLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
