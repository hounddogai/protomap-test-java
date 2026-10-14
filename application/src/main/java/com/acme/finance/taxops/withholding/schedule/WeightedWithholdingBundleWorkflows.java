package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedWithholdingBundleWorkflows {
    private WeightedWithholdingBundleWorkflows() {}

    public static WeightedWithholdingBundleService newWeightedWithholdingBundleService(WeightedWithholdingBundleStore store, Clock clock) {
        return new WeightedWithholdingBundleService(
                store,
                WeightedWithholdingBundleRules.defaultWeightedWithholdingBundleValidator(),
                clock,
                new ArrayList<>(),
                WeightedWithholdingBundleEngines.defaultWeightedWithholdingBundleEngine());
    }
}
