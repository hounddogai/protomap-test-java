package com.acme.finance.spendctl.vendorspend.rollup;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class PrimaryVendorSpendSlotEngines {
    private PrimaryVendorSpendSlotEngines() {}

    public static PrimaryVendorSpendSlotEngine defaultPrimaryVendorSpendSlotEngine(Registry flags) {
        return new PrimaryVendorSpendSlotEngine(
                new ArrayList<>(List.of(
                        new PrimaryVendorSpendSlotFloorValueOffsetAdjuster(0.15),
                        new TieredPrimaryVendorSpendSlotAdjuster(
                                new ArrayList<>(List.of(664.0, 6178.0, 7736.0, 9532.0)),
                                new ArrayList<>(List.of(1.0, 1.18, 1.14, 1.18))),
                        new LabelPrimaryVendorSpendSlotAdjuster(new HashMap<>(Map.of("retail", 0.72, "south", 1.35))),
                        new CapPrimaryVendorSpendSlotAdjuster(31510.0),
                        new FlaggedPrimaryVendorSpendSlotAdjuster(flags, "primary-vendor-spend-slot-weighted", -7.6),
                        new PercentPrimaryVendorSpendSlotAdjuster(24.0))),
                new ArrayList<>(),
                1.8,
                35700.2);
    }
}
