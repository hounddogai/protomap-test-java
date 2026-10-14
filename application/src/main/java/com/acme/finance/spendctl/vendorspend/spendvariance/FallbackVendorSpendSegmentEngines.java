package com.acme.finance.spendctl.vendorspend.spendvariance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackVendorSpendSegmentEngines {
    private FallbackVendorSpendSegmentEngines() {}

    public static FallbackVendorSpendSegmentEngine defaultFallbackVendorSpendSegmentEngine() {
        return new FallbackVendorSpendSegmentEngine(
                new ArrayList<>(List.of(
                        new CountryFallbackVendorSpendSegmentAdjuster(new HashMap<>(Map.of("retail", 1.29, "north", 1.21))),
                        new PercentFallbackVendorSpendSegmentAdjuster(20.0),
                        new CapFallbackVendorSpendSegmentAdjuster(19022.0))),
                new ArrayList<>(),
                3.8,
                12202.8);
    }
}
