package com.acme.finance.spendctl.policybreach.breachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyPolicyBreachSummaryWorkflows {
    private LegacyPolicyBreachSummaryWorkflows() {}

    public static LegacyPolicyBreachSummaryManager newLegacyPolicyBreachSummaryManager(LegacyPolicyBreachSummaryStore store, Clock clock, Registry flags) {
        return new LegacyPolicyBreachSummaryManager(
                store,
                LegacyPolicyBreachSummaryRules.defaultLegacyPolicyBreachSummaryValidator(),
                clock,
                new ArrayList<>(),
                LegacyPolicyBreachSummaryEngines.defaultLegacyPolicyBreachSummaryEngine(flags));
    }
}
