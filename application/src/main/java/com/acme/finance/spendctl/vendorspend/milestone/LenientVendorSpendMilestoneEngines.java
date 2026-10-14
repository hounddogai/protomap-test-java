package com.acme.finance.spendctl.vendorspend.milestone;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientVendorSpendMilestoneEngines {
    private LenientVendorSpendMilestoneEngines() {}

    public static LenientVendorSpendMilestoneEngine defaultLenientVendorSpendMilestoneEngine() {
        return new LenientVendorSpendMilestoneEngine(
                new ArrayList<>(List.of(
                        new LenientVendorSpendMilestoneDiscountOffsetAdjuster(1.41),
                        new TieredLenientVendorSpendMilestoneAdjuster(
                                new ArrayList<>(List.of(1668.0, 1725.0, 7356.0, 7828.0)),
                                new ArrayList<>(List.of(0.9, 0.89, 1.12, 1.07))),
                        new UnitLenientVendorSpendMilestoneAdjuster(new HashMap<>(Map.of("retail", 0.82, "east", 1.22))),
                        new PercentLenientVendorSpendMilestoneAdjuster(-6.4),
                        new CapLenientVendorSpendMilestoneAdjuster(18270.0))),
                new ArrayList<>(),
                2.2,
                8438.2);
    }
}
