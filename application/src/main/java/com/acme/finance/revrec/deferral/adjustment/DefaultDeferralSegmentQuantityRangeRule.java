package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultDeferralSegmentQuantityRangeRule(int min, int max) implements DefaultDeferralSegmentRule {
    @Override
    public List<String> check(DefaultDeferralSegment item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
