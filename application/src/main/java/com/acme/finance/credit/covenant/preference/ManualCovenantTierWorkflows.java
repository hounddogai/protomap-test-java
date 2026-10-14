package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualCovenantTierWorkflows {
    private ManualCovenantTierWorkflows() {}

    public static ManualCovenantTierWorkflow newManualCovenantTierWorkflow(ManualCovenantTierStore store, Clock clock, Registry flags) {
        return new ManualCovenantTierWorkflow(
                store,
                ManualCovenantTierRules.defaultManualCovenantTierValidator(),
                clock,
                new ArrayList<>(),
                ManualCovenantTierEngines.defaultManualCovenantTierEngine(flags));
    }
}
