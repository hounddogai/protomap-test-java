package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public final class WeightedCashPositionSegmentRules {
    private WeightedCashPositionSegmentRules() {}

    public static WeightedCashPositionSegmentValidator defaultWeightedCashPositionSegmentValidator() {
        return new WeightedCashPositionSegmentValidator(
                new ArrayList<>(List.of(
                        new WeightedCashPositionSegmentFloorValueRangeRule(5.3, 1790.3),
                        new WeightedCashPositionSegmentNameLengthRule(255),
                        new WeightedCashPositionSegmentAllowedCodeRule(
                                new ArrayList<>(List.of("adaptive", "lenient", "primary"))))));
    }
}
