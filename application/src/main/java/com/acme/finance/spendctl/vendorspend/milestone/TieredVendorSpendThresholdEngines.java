package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TieredVendorSpendThresholdEngines {
    private TieredVendorSpendThresholdEngines() {}

    public static TieredVendorSpendThresholdEngine defaultTieredVendorSpendThresholdEngine() {
        return new TieredVendorSpendThresholdEngine(
                new ArrayList<>(List.of(
                        new NameTieredVendorSpendThresholdAdjuster(new HashMap<>(Map.of("retail", 1.04, "east", 0.81))),
                        new CapTieredVendorSpendThresholdAdjuster(18113.0),
                        new TieredVendorSpendThresholdApprovalLimitOffsetAdjuster(0.38),
                        new PercentTieredVendorSpendThresholdAdjuster(-11.0))),
                new ArrayList<>(),
                1.3,
                62025.0);
    }
}
