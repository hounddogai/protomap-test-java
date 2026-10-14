package com.acme.finance.revrec.performanceobligation.primaryobligationsegment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AdaptivePerformanceObligationPolicyWorkflows {
    private AdaptivePerformanceObligationPolicyWorkflows() {}

    public static AdaptivePerformanceObligationPolicyDesk newAdaptivePerformanceObligationPolicyDesk(AdaptivePerformanceObligationPolicyStore store, Clock clock) {
        return new AdaptivePerformanceObligationPolicyDesk(
                store,
                AdaptivePerformanceObligationPolicyRules.defaultAdaptivePerformanceObligationPolicyValidator(),
                clock,
                new ArrayList<>());
    }
}
