package com.acme.finance.taxops.taxreturn.preference;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnPreferenceEngines {
    private TaxReturnPreferenceEngines() {}

    public static TaxReturnPreferenceEngine defaultTaxReturnPreferenceEngine() {
        return new TaxReturnPreferenceEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnPreferenceAdjuster(-21.5),
                        new TieredTaxReturnPreferenceAdjuster(
                                new ArrayList<>(List.of(5679.0, 9022.0)),
                                new ArrayList<>(List.of(0.97, 0.8))),
                        new RoundingTaxReturnPreferenceAdjuster(0.5))),
                new ArrayList<>(),
                1.1,
                88611.0);
    }
}
