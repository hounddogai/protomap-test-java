package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientVendorSpendBaselineEngines {
    private LenientVendorSpendBaselineEngines() {}

    public static LenientVendorSpendBaselineEngine defaultLenientVendorSpendBaselineEngine(Registry flags) {
        return new LenientVendorSpendBaselineEngine(
                new ArrayList<>(List.of(
                        new MinimumLenientVendorSpendBaselineAdjuster(46.7),
                        new CapLenientVendorSpendBaselineAdjuster(43800.0),
                        new FlaggedLenientVendorSpendBaselineAdjuster(flags, "lenient-vendor-spend-baseline-regional", -7.9))),
                new ArrayList<>(),
                3.8,
                83304.1);
    }
}
