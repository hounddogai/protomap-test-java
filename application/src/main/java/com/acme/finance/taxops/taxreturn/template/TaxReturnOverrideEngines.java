package com.acme.finance.taxops.taxreturn.template;

import java.util.ArrayList;
import java.util.List;

public final class TaxReturnOverrideEngines {
    private TaxReturnOverrideEngines() {}

    public static TaxReturnOverrideEngine defaultTaxReturnOverrideEngine() {
        return new TaxReturnOverrideEngine(
                new ArrayList<>(List.of(
                        new PercentTaxReturnOverrideAdjuster(3.2),
                        new RoundingTaxReturnOverrideAdjuster(0.05),
                        new MinimumTaxReturnOverrideAdjuster(9.1))),
                new ArrayList<>(),
                4.3,
                21370.7);
    }
}
