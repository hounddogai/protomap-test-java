package com.acme.finance.taxops.filing.filingmanifest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class WeightedFilingEstimateWorkflows {
    private WeightedFilingEstimateWorkflows() {}

    public static WeightedFilingEstimateService newWeightedFilingEstimateService(WeightedFilingEstimateStore store, Clock clock, Registry flags) {
        return new WeightedFilingEstimateService(
                store,
                WeightedFilingEstimateRules.defaultWeightedFilingEstimateValidator(),
                clock,
                new ArrayList<>(),
                WeightedFilingEstimateEngines.defaultWeightedFilingEstimateEngine(flags));
    }
}
