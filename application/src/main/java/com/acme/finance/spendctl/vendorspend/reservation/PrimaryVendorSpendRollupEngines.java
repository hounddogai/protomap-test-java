package com.acme.finance.spendctl.vendorspend.reservation;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryVendorSpendRollupEngines {
    private PrimaryVendorSpendRollupEngines() {}

    public static PrimaryVendorSpendRollupEngine defaultPrimaryVendorSpendRollupEngine(Registry flags) {
        return new PrimaryVendorSpendRollupEngine(
                new ArrayList<>(List.of(
                        new TieredPrimaryVendorSpendRollupAdjuster(
                                new ArrayList<>(List.of(1388.0, 3236.0, 5034.0, 5424.0)),
                                new ArrayList<>(List.of(0.84, 1.02, 1.18, 0.91))),
                        new SourcePrimaryVendorSpendRollupAdjuster(new HashMap<>(Map.of("retail", 1.4, "central", 1.39))),
                        new FlaggedPrimaryVendorSpendRollupAdjuster(flags, "primary-vendor-spend-rollup-legacy", -3.1),
                        new CapPrimaryVendorSpendRollupAdjuster(20172.0))),
                new ArrayList<>(),
                0.6,
                85845.4);
    }
}
