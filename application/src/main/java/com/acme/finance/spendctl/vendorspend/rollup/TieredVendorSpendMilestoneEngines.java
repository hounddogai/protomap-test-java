package com.acme.finance.spendctl.vendorspend.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredVendorSpendMilestoneEngines {
    private TieredVendorSpendMilestoneEngines() {}

    public static TieredVendorSpendMilestoneEngine defaultTieredVendorSpendMilestoneEngine() {
        return new TieredVendorSpendMilestoneEngine(
                new ArrayList<>(List.of(
                        new CapTieredVendorSpendMilestoneAdjuster(23073.0),
                        new PercentTieredVendorSpendMilestoneAdjuster(-21.3),
                        new RoundingTieredVendorSpendMilestoneAdjuster(5.0),
                        new TieredTieredVendorSpendMilestoneAdjuster(
                                new ArrayList<>(List.of(2082.0, 5002.0, 8665.0, 8849.0)),
                                new ArrayList<>(List.of(0.84, 0.91, 1.18, 1.15))),
                        new SourceTieredVendorSpendMilestoneAdjuster(
                                new HashMap<>(Map.of("east", 1.02, "retail", 1.26, "central", 1.39))),
                        new TieredVendorSpendMilestoneExpiresAtOffsetAdjuster(0.12))),
                new ArrayList<>(),
                0.2,
                15451.8);
    }
}
