package com.acme.finance.spendctl.vendorspend.adjustment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendAdjustmentEngines {
    private VendorSpendAdjustmentEngines() {}

    public static VendorSpendAdjustmentEngine defaultVendorSpendAdjustmentEngine(Registry flags) {
        return new VendorSpendAdjustmentEngine(
                new ArrayList<>(List.of(
                        new MinimumVendorSpendAdjustmentAdjuster(46.3),
                        new PercentVendorSpendAdjustmentAdjuster(9.6),
                        new RoundingVendorSpendAdjustmentAdjuster(5.0),
                        new CapVendorSpendAdjustmentAdjuster(37781.0),
                        new FlaggedVendorSpendAdjustmentAdjuster(flags, "vendor-spend-adjustment-strict", -6.5))),
                new ArrayList<>(),
                0.5,
                93657.2);
    }
}
