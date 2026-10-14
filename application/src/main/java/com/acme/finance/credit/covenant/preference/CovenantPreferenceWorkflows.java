package com.acme.finance.credit.covenant.preference;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class CovenantPreferenceWorkflows {
    private CovenantPreferenceWorkflows() {}

    public static CovenantPreferenceManager newCovenantPreferenceManager(CovenantPreferenceStore store, Clock clock, Registry flags) {
        return new CovenantPreferenceManager(
                store,
                CovenantPreferenceRules.defaultCovenantPreferenceValidator(),
                clock,
                new ArrayList<>(),
                CovenantPreferenceEngines.defaultCovenantPreferenceEngine(flags));
    }
}
