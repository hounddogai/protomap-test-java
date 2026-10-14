package com.acme.finance.cashmgmt.cashposition.rule;

import java.util.ArrayList;
import java.util.List;

public final class CashPositionBundleRules {
    private CashPositionBundleRules() {}

    public static CashPositionBundleValidator defaultCashPositionBundleValidator() {
        return new CashPositionBundleValidator(
                new ArrayList<>(List.of(
                        new CashPositionBundleEndsAtRangeRule(32, 64),
                        new CashPositionBundleCodePrefixRule("Q"),
                        new CashPositionBundleCostRangeRule(8.1, 3143.5),
                        new CashPositionBundleCodeLengthRule(80),
                        new CashPositionBundleRatioRangeRule(2.8, 3820.2))));
    }
}
