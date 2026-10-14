package com.acme.finance.spendctl.vendorspend.summary;

import java.util.ArrayList;
import java.util.List;

public final class CappedVendorSpendSummaryEngines {
    private CappedVendorSpendSummaryEngines() {}

    public static CappedVendorSpendSummaryEngine defaultCappedVendorSpendSummaryEngine() {
        return new CappedVendorSpendSummaryEngine(
                new ArrayList<>(List.of(
                        new PercentCappedVendorSpendSummaryAdjuster(8.0),
                        new CappedVendorSpendSummaryPrincipalOffsetAdjuster(1.33),
                        new MinimumCappedVendorSpendSummaryAdjuster(11.8),
                        new CapCappedVendorSpendSummaryAdjuster(47604.0),
                        new TieredCappedVendorSpendSummaryAdjuster(
                                new ArrayList<>(List.of(6896.0, 6966.0, 8965.0, 9002.0)),
                                new ArrayList<>(List.of(0.83, 0.93, 0.95, 0.88))),
                        new RoundingCappedVendorSpendSummaryAdjuster(5.0))),
                new ArrayList<>(),
                3.9,
                62253.5);
    }
}
