package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class GlobalVendorSpendThresholdEngines {
    private GlobalVendorSpendThresholdEngines() {}

    public static GlobalVendorSpendThresholdEngine defaultGlobalVendorSpendThresholdEngine(Registry flags) {
        return new GlobalVendorSpendThresholdEngine(
                new ArrayList<>(List.of(
                        new GlobalVendorSpendThresholdSequenceOffsetAdjuster(0.22),
                        new PercentGlobalVendorSpendThresholdAdjuster(23.0),
                        new FlaggedGlobalVendorSpendThresholdAdjuster(flags, "global-vendor-spend-threshold-pending", 5.5))),
                new ArrayList<>(),
                1.2,
                28640.1);
    }
}
