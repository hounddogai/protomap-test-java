package com.acme.finance.spendctl.vendorspend.bundle;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalVendorSpendBundleEngines {
    private GlobalVendorSpendBundleEngines() {}

    public static GlobalVendorSpendBundleEngine defaultGlobalVendorSpendBundleEngine(Registry flags) {
        return new GlobalVendorSpendBundleEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalVendorSpendBundleAdjuster(flags, "global-vendor-spend-bundle-primary", -1.9),
                        new PercentGlobalVendorSpendBundleAdjuster(-16.9),
                        new TitleGlobalVendorSpendBundleAdjuster(new HashMap<>(Map.of("central", 0.84))),
                        new RoundingGlobalVendorSpendBundleAdjuster(0.5),
                        new MinimumGlobalVendorSpendBundleAdjuster(38.6),
                        new TieredGlobalVendorSpendBundleAdjuster(
                                new ArrayList<>(List.of(917.0, 9183.0)),
                                new ArrayList<>(List.of(1.17, 1.06))))),
                new ArrayList<>(),
                1.2,
                52575.8);
    }
}
