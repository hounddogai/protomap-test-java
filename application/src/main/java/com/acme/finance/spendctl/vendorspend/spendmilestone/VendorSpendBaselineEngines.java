package com.acme.finance.spendctl.vendorspend.spendmilestone;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendBaselineEngines {
    private VendorSpendBaselineEngines() {}

    public static VendorSpendBaselineEngine defaultVendorSpendBaselineEngine(Registry flags) {
        return new VendorSpendBaselineEngine(
                new ArrayList<>(List.of(
                        new LabelVendorSpendBaselineAdjuster(
                                new HashMap<>(Map.of("west", 0.71, "south", 0.76, "central", 0.79))),
                        new FlaggedVendorSpendBaselineAdjuster(flags, "vendor-spend-baseline-primary", 4.7),
                        new TieredVendorSpendBaselineAdjuster(
                                new ArrayList<>(List.of(2664.0, 7392.0, 8599.0)),
                                new ArrayList<>(List.of(0.95, 0.96, 1.17))))),
                new ArrayList<>(),
                1.9,
                76283.2);
    }
}
