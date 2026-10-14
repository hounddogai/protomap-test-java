package com.acme.finance.fpna.driver.summary;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveDriverWindowWorkflows {
    private AdaptiveDriverWindowWorkflows() {}

    public static AdaptiveDriverWindowCoordinator newAdaptiveDriverWindowCoordinator(AdaptiveDriverWindowStore store, Clock clock) {
        return new AdaptiveDriverWindowCoordinator(
                store,
                AdaptiveDriverWindowRules.defaultAdaptiveDriverWindowValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveDriverWindowEngines.defaultAdaptiveDriverWindowEngine());
    }
}
