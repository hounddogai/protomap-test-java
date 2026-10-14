package com.acme.finance.leasing.amortization.amortizationdraft;

import java.util.ArrayList;
import java.util.List;

public final class RegionalAmortizationDraftEngines {
    private RegionalAmortizationDraftEngines() {}

    public static RegionalAmortizationDraftEngine defaultRegionalAmortizationDraftEngine() {
        return new RegionalAmortizationDraftEngine(
                new ArrayList<>(List.of(
                        new RoundingRegionalAmortizationDraftAdjuster(1.0),
                        new CapRegionalAmortizationDraftAdjuster(43883.0),
                        new RegionalAmortizationDraftUpdatedAtOffsetAdjuster(0.96),
                        new TieredRegionalAmortizationDraftAdjuster(
                                new ArrayList<>(List.of(183.0, 5885.0)),
                                new ArrayList<>(List.of(0.83, 1.05))))),
                new ArrayList<>(),
                3.7,
                92454.8);
    }
}
