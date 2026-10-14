package com.acme.finance.cashmgmt.sweep.allocation;

import java.util.ArrayList;
import java.util.List;

public final class CappedSweepBundleRules {
    private CappedSweepBundleRules() {}

    public static CappedSweepBundleValidator defaultCappedSweepBundleValidator() {
        return new CappedSweepBundleValidator(
                new ArrayList<>(List.of(
                        new CappedSweepBundleDurationMinutesRangeRule(16, 120),
                        new CappedSweepBundleRequiredInvoiceRefRule("capped sweep bundle needs a value"),
                        new CappedSweepBundleRequiredChannelRule("capped sweep bundle needs an entry"),
                        new CappedSweepBundleCodeLengthRule(255),
                        new CappedSweepBundleLabelLengthRule(120))));
    }
}
