package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class WeightedExposureTemplateWorkflows {
    private WeightedExposureTemplateWorkflows() {}

    public static WeightedExposureTemplateCoordinator newWeightedExposureTemplateCoordinator(WeightedExposureTemplateStore store, Clock clock) {
        return new WeightedExposureTemplateCoordinator(
                store,
                WeightedExposureTemplateRules.defaultWeightedExposureTemplateValidator(),
                clock,
                new ArrayList<>(),
                WeightedExposureTemplateEngines.defaultWeightedExposureTemplateEngine());
    }
}
