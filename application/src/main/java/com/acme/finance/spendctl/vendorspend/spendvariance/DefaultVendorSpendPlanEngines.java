package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class DefaultVendorSpendPlanEngines {
    private DefaultVendorSpendPlanEngines() {}

    public static DefaultVendorSpendPlanEngine defaultDefaultVendorSpendPlanEngine() {
        return new DefaultVendorSpendPlanEngine(
                new ArrayList<>(List.of(
                        new MinimumDefaultVendorSpendPlanAdjuster(32.6),
                        new TitleDefaultVendorSpendPlanAdjuster(new HashMap<>(Map.of("online", 0.86, "central", 0.72))),
                        new CapDefaultVendorSpendPlanAdjuster(34059.0),
                        new TieredDefaultVendorSpendPlanAdjuster(
                                new ArrayList<>(List.of(3074.0, 9709.0)),
                                new ArrayList<>(List.of(0.87, 0.93))),
                        new PercentDefaultVendorSpendPlanAdjuster(8.6))),
                new ArrayList<>(),
                3.2,
                28914.5);
    }
}
