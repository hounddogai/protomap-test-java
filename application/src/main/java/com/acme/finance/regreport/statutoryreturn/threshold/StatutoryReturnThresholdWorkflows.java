package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class StatutoryReturnThresholdWorkflows {
    private StatutoryReturnThresholdWorkflows() {}

    public static StatutoryReturnThresholdWorkflow newStatutoryReturnThresholdWorkflow(StatutoryReturnThresholdStore store, Clock clock, Registry flags) {
        return new StatutoryReturnThresholdWorkflow(
                store,
                StatutoryReturnThresholdRules.defaultStatutoryReturnThresholdValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnThresholdEngines.defaultStatutoryReturnThresholdEngine(flags));
    }
}
