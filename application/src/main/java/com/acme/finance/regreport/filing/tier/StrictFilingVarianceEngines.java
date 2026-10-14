package com.acme.finance.regreport.filing.tier;

import java.util.ArrayList;
import java.util.List;

public final class StrictFilingVarianceEngines {
    private StrictFilingVarianceEngines() {}

    public static StrictFilingVarianceEngine defaultStrictFilingVarianceEngine() {
        return new StrictFilingVarianceEngine(
                new ArrayList<>(List.of(
                        new MinimumStrictFilingVarianceAdjuster(41.4),
                        new StrictFilingVariancePrincipalOffsetAdjuster(0.95),
                        new PercentStrictFilingVarianceAdjuster(-5.3))),
                new ArrayList<>(),
                4.0,
                45234.9);
    }
}
