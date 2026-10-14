package com.acme.finance.credit.exposure.exposurebundle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveExposureBundleWorkflows {
    private AdaptiveExposureBundleWorkflows() {}

    public static AdaptiveExposureBundleService newAdaptiveExposureBundleService(AdaptiveExposureBundleStore store, Clock clock) {
        return new AdaptiveExposureBundleService(
                store,
                AdaptiveExposureBundleRules.defaultAdaptiveExposureBundleValidator(),
                clock,
                new ArrayList<>());
    }
}
