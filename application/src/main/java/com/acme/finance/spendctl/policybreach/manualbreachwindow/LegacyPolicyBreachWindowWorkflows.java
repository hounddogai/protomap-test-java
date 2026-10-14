package com.acme.finance.spendctl.policybreach.manualbreachwindow;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LegacyPolicyBreachWindowWorkflows {
    private LegacyPolicyBreachWindowWorkflows() {}

    public static LegacyPolicyBreachWindowManager newLegacyPolicyBreachWindowManager(LegacyPolicyBreachWindowStore store, Clock clock, Registry flags) {
        return new LegacyPolicyBreachWindowManager(
                store,
                LegacyPolicyBreachWindowRules.defaultLegacyPolicyBreachWindowValidator(),
                clock,
                new ArrayList<>(),
                LegacyPolicyBreachWindowEngines.defaultLegacyPolicyBreachWindowEngine(flags));
    }
}
