package com.acme.finance.spendctl.vendorspend.schedule;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class VendorSpendVarianceEngines {
    private VendorSpendVarianceEngines() {}

    public static VendorSpendVarianceEngine defaultVendorSpendVarianceEngine(Registry flags) {
        return new VendorSpendVarianceEngine(
                new ArrayList<>(List.of(
                        new PercentVendorSpendVarianceAdjuster(-14.1),
                        new TieredVendorSpendVarianceAdjuster(
                                new ArrayList<>(List.of(6593.0, 7364.0)),
                                new ArrayList<>(List.of(0.83, 1.11))),
                        new FlaggedVendorSpendVarianceAdjuster(flags, "vendor-spend-variance-batched", -4.3))),
                new ArrayList<>(),
                0.2,
                91772.8);
    }
}
