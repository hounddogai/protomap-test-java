package com.acme.finance.cashmgmt.cashposition.target;

import java.util.ArrayList;
import java.util.List;

public final class ManualCashPositionBundleRules {
    private ManualCashPositionBundleRules() {}

    public static ManualCashPositionBundleValidator defaultManualCashPositionBundleValidator() {
        return new ManualCashPositionBundleValidator(
                new ArrayList<>(List.of(
                        new ManualCashPositionBundleTaxRateRangeRule(1.8, 1604.9),
                        new ManualCashPositionBundleNameLengthRule(255),
                        new ManualCashPositionBundleRetriesRangeRule(32, 3600),
                        new ManualCashPositionBundleCapacityRangeRule(80, 255),
                        new ManualCashPositionBundleCodeLengthRule(16))));
    }
}
