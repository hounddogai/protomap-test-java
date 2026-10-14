package com.acme.finance.cashmgmt.cashposition.positiontemplate;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionSegmentRules {
    private CashPositionSegmentRules() {}

    public static CashPositionSegmentValidator defaultCashPositionSegmentValidator() {
        return new CashPositionSegmentValidator(
                new ArrayList<>(List.of(
                        new CashPositionSegmentGraceDaysRangeRule(16, 1000),
                        new CashPositionSegmentRequiredSourceRule("cash position segment needs this field"),
                        new CashPositionSegmentNameLengthRule(80),
                        new CashPositionSegmentRequiredNameRule("cash position segment needs this field"),
                        new CashPositionSegmentTitleLengthRule(80),
                        new CashPositionSegmentRequiredTitleRule("cash position segment needs a value"))));
    }
}
