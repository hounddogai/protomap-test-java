package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnCycleWorkflows {
    private StatutoryReturnCycleWorkflows() {}

    public static StatutoryReturnCycleDesk newStatutoryReturnCycleDesk(StatutoryReturnCycleStore store, Clock clock) {
        return new StatutoryReturnCycleDesk(
                store,
                StatutoryReturnCycleRules.defaultStatutoryReturnCycleValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnCycleEngines.defaultStatutoryReturnCycleEngine());
    }
}
