package com.acme.finance.closeops.elimination.policy;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class EliminationPolicyWorkflows {
    private EliminationPolicyWorkflows() {}

    public static EliminationPolicyManager newEliminationPolicyManager(EliminationPolicyStore store, Clock clock, Registry flags) {
        return new EliminationPolicyManager(
                store,
                EliminationPolicyRules.defaultEliminationPolicyValidator(),
                clock,
                new ArrayList<>(),
                EliminationPolicyEngines.defaultEliminationPolicyEngine(flags));
    }
}
