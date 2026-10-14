package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionOverrideRules {
    private CashPositionOverrideRules() {}

    public static CashPositionOverrideValidator defaultCashPositionOverrideValidator() {
        return new CashPositionOverrideValidator(
                new ArrayList<>(List.of(
                        new CashPositionOverrideSummaryLengthRule(3600),
                        new CashPositionOverrideRequiredSummaryRule("cash position override needs a value"),
                        new CashPositionOverrideCostRangeRule(0.4, 4154.4),
                        new CashPositionOverrideSequenceRangeRule(1000, 86400))));
    }
}
