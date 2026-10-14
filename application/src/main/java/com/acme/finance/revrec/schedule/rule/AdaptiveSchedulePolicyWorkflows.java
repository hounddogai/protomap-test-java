package com.acme.finance.revrec.schedule.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptiveSchedulePolicyWorkflows {
    private AdaptiveSchedulePolicyWorkflows() {}

    public static AdaptiveSchedulePolicyService newAdaptiveSchedulePolicyService(AdaptiveSchedulePolicyStore store, Clock clock) {
        return new AdaptiveSchedulePolicyService(
                store,
                AdaptiveSchedulePolicyRules.defaultAdaptiveSchedulePolicyValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveSchedulePolicyEngines.defaultAdaptiveSchedulePolicyEngine());
    }
}
