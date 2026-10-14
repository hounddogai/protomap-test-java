package com.acme.finance.cashmgmt.cashposition.segment;

import java.util.ArrayList;
import java.util.List;

public final class ScheduledCashPositionBundleRules {
    private ScheduledCashPositionBundleRules() {}

    public static ScheduledCashPositionBundleValidator defaultScheduledCashPositionBundleValidator() {
        return new ScheduledCashPositionBundleValidator(
                new ArrayList<>(List.of(
                        new ScheduledCashPositionBundleTitleLengthRule(32),
                        new ScheduledCashPositionBundleAllowedCodeRule(new ArrayList<>()),
                        new ScheduledCashPositionBundleRequiredChecksumRule("scheduled cash position bundle needs this field"),
                        new ScheduledCashPositionBundleChecksumLengthRule(120),
                        new ScheduledCashPositionBundleRequiredTitleRule("scheduled cash position bundle needs an entry"))));
    }
}
