package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveExposureMetricWorkflows {
    private AdaptiveExposureMetricWorkflows() {}

    public static AdaptiveExposureMetricCoordinator newAdaptiveExposureMetricCoordinator(AdaptiveExposureMetricStore store, Clock clock, Registry flags) {
        return new AdaptiveExposureMetricCoordinator(
                store,
                AdaptiveExposureMetricRules.defaultAdaptiveExposureMetricValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveExposureMetricEngines.defaultAdaptiveExposureMetricEngine(flags));
    }
}
