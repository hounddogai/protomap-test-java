package com.acme.finance.closeops.elimination.preference;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class EliminationPreferenceWorkflows {
    private EliminationPreferenceWorkflows() {}

    public static EliminationPreferenceWorkflow newEliminationPreferenceWorkflow(EliminationPreferenceStore store, Clock clock) {
        return new EliminationPreferenceWorkflow(
                store,
                EliminationPreferenceRules.defaultEliminationPreferenceValidator(),
                clock,
                new ArrayList<>(),
                EliminationPreferenceEngines.defaultEliminationPreferenceEngine());
    }
}
