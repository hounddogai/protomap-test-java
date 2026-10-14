package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualPolicyBreachOverrideWorkflows {
    private ManualPolicyBreachOverrideWorkflows() {}

    public static ManualPolicyBreachOverrideManager newManualPolicyBreachOverrideManager(ManualPolicyBreachOverrideStore store, Clock clock, Registry flags) {
        return new ManualPolicyBreachOverrideManager(
                store,
                ManualPolicyBreachOverrideRules.defaultManualPolicyBreachOverrideValidator(),
                clock,
                new ArrayList<>(),
                ManualPolicyBreachOverrideEngines.defaultManualPolicyBreachOverrideEngine(flags));
    }
}
