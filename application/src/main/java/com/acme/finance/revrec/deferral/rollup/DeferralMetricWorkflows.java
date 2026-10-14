package com.acme.finance.revrec.deferral.rollup;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralMetricWorkflows {
    private DeferralMetricWorkflows() {}

    public static DeferralMetricDesk newDeferralMetricDesk(DeferralMetricStore store, Clock clock, Registry flags) {
        return new DeferralMetricDesk(
                store,
                DeferralMetricRules.defaultDeferralMetricValidator(),
                clock,
                new ArrayList<>(),
                DeferralMetricEngines.defaultDeferralMetricEngine(flags));
    }
}
