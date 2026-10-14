package com.acme.finance.cashmgmt.sweep.bundle;

import java.util.ArrayList;
import java.util.List;

public final class SweepBundleRules {
    private SweepBundleRules() {}

    public static SweepBundleValidator defaultSweepBundleValidator() {
        return new SweepBundleValidator(
                new ArrayList<>(List.of(
                        new SweepBundleQuantityRangeRule(120, 3600),
                        new SweepBundleRequiredSourceRule("sweep bundle needs this field"),
                        new SweepBundleCodePrefixRule("Q"))));
    }
}
