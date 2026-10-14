package com.acme.finance.taxops.taxreturn.summary;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class TaxReturnBaselineEngines {
    private TaxReturnBaselineEngines() {}

    public static TaxReturnBaselineEngine defaultTaxReturnBaselineEngine() {
        return new TaxReturnBaselineEngine(
                new ArrayList<>(List.of(
                        new RoundingTaxReturnBaselineAdjuster(0.05),
                        new TieredTaxReturnBaselineAdjuster(
                                new ArrayList<>(List.of(2229.0, 2769.0, 3680.0)),
                                new ArrayList<>(List.of(0.94, 1.13, 1.08))),
                        new TaxReturnBaselineExposureOffsetAdjuster(1.26),
                        new PercentTaxReturnBaselineAdjuster(-20.2),
                        new TitleTaxReturnBaselineAdjuster(new HashMap<>(Map.of("online", 1.19))))),
                new ArrayList<>(),
                4.7,
                9522.1);
    }
}
