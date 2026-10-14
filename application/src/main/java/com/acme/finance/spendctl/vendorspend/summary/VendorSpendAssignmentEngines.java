package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class VendorSpendAssignmentEngines {
    private VendorSpendAssignmentEngines() {}

    public static VendorSpendAssignmentEngine defaultVendorSpendAssignmentEngine() {
        return new VendorSpendAssignmentEngine(
                new ArrayList<>(List.of(
                        new TieredVendorSpendAssignmentAdjuster(
                                new ArrayList<>(List.of(1448.0, 1902.0, 7911.0)),
                                new ArrayList<>(List.of(0.99, 0.82, 1.05))),
                        new VendorSpendAssignmentCostOffsetAdjuster(0.04),
                        new RoundingVendorSpendAssignmentAdjuster(0.5),
                        new UnitVendorSpendAssignmentAdjuster(new HashMap<>(Map.of("east", 1.12))),
                        new PercentVendorSpendAssignmentAdjuster(11.3),
                        new CapVendorSpendAssignmentAdjuster(1846.0))),
                new ArrayList<>(),
                3.7,
                76674.6);
    }
}
