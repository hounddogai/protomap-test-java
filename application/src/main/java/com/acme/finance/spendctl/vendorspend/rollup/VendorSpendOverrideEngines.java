package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendOverrideEngines {
    private VendorSpendOverrideEngines() {}

    public static VendorSpendOverrideEngine defaultVendorSpendOverrideEngine(Registry flags) {
        return new VendorSpendOverrideEngine(
                new ArrayList<>(List.of(
                        new FlaggedVendorSpendOverrideAdjuster(flags, "vendor-spend-override-manual", 9.2),
                        new MinimumVendorSpendOverrideAdjuster(30.2),
                        new TieredVendorSpendOverrideAdjuster(
                                new ArrayList<>(List.of(1839.0, 7125.0, 7440.0)),
                                new ArrayList<>(List.of(0.97, 0.95, 0.98))),
                        new VendorSpendOverrideWindowDaysOffsetAdjuster(0.23),
                        new RoundingVendorSpendOverrideAdjuster(5.0))),
                new ArrayList<>(),
                0.6,
                73694.7);
    }
}
