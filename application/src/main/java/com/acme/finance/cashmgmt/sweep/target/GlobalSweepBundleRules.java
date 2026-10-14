package com.acme.finance.cashmgmt.sweep.target;

import java.util.ArrayList;
import java.util.List;

public final class GlobalSweepBundleRules {
    private GlobalSweepBundleRules() {}

    public static GlobalSweepBundleValidator defaultGlobalSweepBundleValidator() {
        return new GlobalSweepBundleValidator(
                new ArrayList<>(List.of(
                        new GlobalSweepBundleAllowedInvoiceRefRule(new ArrayList<>(List.of("manual", "primary", "tiered"))),
                        new GlobalSweepBundleRequiredCategoryRule("global sweep bundle needs a value"),
                        new GlobalSweepBundleDurationMinutesRangeRule(64, 86400))));
    }
}
