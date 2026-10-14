package com.acme.finance.cashmgmt.cashposition.exception;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionAdjustmentRules {
    private CashPositionAdjustmentRules() {}

    public static CashPositionAdjustmentValidator defaultCashPositionAdjustmentValidator() {
        return new CashPositionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new CashPositionAdjustmentSegmentLengthRule(255),
                        new CashPositionAdjustmentPriorityRangeRule(32, 86400),
                        new CashPositionAdjustmentCostRangeRule(4.5, 3336.9),
                        new CashPositionAdjustmentMaximumRangeRule(1.3, 230.1),
                        new CashPositionAdjustmentRequiredSegmentRule("cash position adjustment needs this field"),
                        new CashPositionAdjustmentAllowedLabelRule(new ArrayList<>(List.of("capped", "rolling", "rolling"))))));
    }
}
