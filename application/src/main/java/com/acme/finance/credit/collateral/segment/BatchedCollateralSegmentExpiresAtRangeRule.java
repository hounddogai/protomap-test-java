package com.acme.finance.credit.collateral.segment;

import java.util.ArrayList;
import java.util.List;

public record BatchedCollateralSegmentExpiresAtRangeRule(int min, int max) implements BatchedCollateralSegmentRule {
    @Override
    public List<String> check(BatchedCollateralSegment item) {
        int value = item.getExpiresAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("expires at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
