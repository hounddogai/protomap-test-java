package com.acme.finance.spendctl.vendorspend.spendvariance;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingVendorSpendVarianceEngines {
    private RollingVendorSpendVarianceEngines() {}

    public static RollingVendorSpendVarianceEngine defaultRollingVendorSpendVarianceEngine(Registry flags) {
        return new RollingVendorSpendVarianceEngine(
                new ArrayList<>(List.of(
                        new TieredRollingVendorSpendVarianceAdjuster(
                                new ArrayList<>(List.of(6153.0, 9561.0)),
                                new ArrayList<>(List.of(0.9, 1.02))),
                        new FlaggedRollingVendorSpendVarianceAdjuster(flags, "rolling-vendor-spend-variance-global", -9.6),
                        new MinimumRollingVendorSpendVarianceAdjuster(15.8),
                        new CategoryRollingVendorSpendVarianceAdjuster(new HashMap<>(Map.of("central", 1.25))),
                        new RollingVendorSpendVarianceStartsAtOffsetAdjuster(1.23),
                        new RoundingRollingVendorSpendVarianceAdjuster(0.1))),
                new ArrayList<>(),
                0.4,
                66016.3);
    }
}
