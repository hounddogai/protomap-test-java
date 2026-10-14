package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendThresholdEngines {
    private VendorSpendThresholdEngines() {}

    public static VendorSpendThresholdEngine defaultVendorSpendThresholdEngine(Registry flags) {
        return new VendorSpendThresholdEngine(
                new ArrayList<>(List.of(
                        new VendorSpendThresholdCreatedAtOffsetAdjuster(1.85),
                        new FlaggedVendorSpendThresholdAdjuster(flags, "vendor-spend-threshold-pending", -3.0),
                        new PercentVendorSpendThresholdAdjuster(3.0))),
                new ArrayList<>(),
                4.1,
                22285.1);
    }
}
