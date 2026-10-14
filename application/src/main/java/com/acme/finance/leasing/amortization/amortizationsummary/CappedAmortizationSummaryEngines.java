package com.acme.finance.leasing.amortization.amortizationsummary;

import java.util.ArrayList;
import java.util.List;

public final class CappedAmortizationSummaryEngines {
    private CappedAmortizationSummaryEngines() {}

    public static CappedAmortizationSummaryEngine defaultCappedAmortizationSummaryEngine() {
        return new CappedAmortizationSummaryEngine(
                new ArrayList<>(List.of(
                        new CappedAmortizationSummaryVersionOffsetAdjuster(0.49),
                        new RoundingCappedAmortizationSummaryAdjuster(0.05),
                        new TieredCappedAmortizationSummaryAdjuster(
                                new ArrayList<>(List.of(3461.0, 3814.0)),
                                new ArrayList<>(List.of(1.19, 1.07))))),
                new ArrayList<>(),
                2.0,
                82952.3);
    }
}
