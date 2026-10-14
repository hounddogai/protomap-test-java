package com.acme.finance.closeops.periodclose.variance;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PeriodClosePolicyWorkflows {
    private PeriodClosePolicyWorkflows() {}

    public static PeriodClosePolicyService newPeriodClosePolicyService(PeriodClosePolicyStore store, Clock clock, Registry flags) {
        return new PeriodClosePolicyService(
                store,
                PeriodClosePolicyRules.defaultPeriodClosePolicyValidator(),
                clock,
                new ArrayList<>(),
                PeriodClosePolicyEngines.defaultPeriodClosePolicyEngine(flags));
    }
}
