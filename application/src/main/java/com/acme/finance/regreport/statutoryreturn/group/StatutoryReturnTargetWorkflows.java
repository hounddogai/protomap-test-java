package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StatutoryReturnTargetWorkflows {
    private StatutoryReturnTargetWorkflows() {}

    public static StatutoryReturnTargetCoordinator newStatutoryReturnTargetCoordinator(StatutoryReturnTargetStore store, Clock clock, Registry flags) {
        return new StatutoryReturnTargetCoordinator(
                store,
                StatutoryReturnTargetRules.defaultStatutoryReturnTargetValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnTargetEngines.defaultStatutoryReturnTargetEngine(flags));
    }
}
