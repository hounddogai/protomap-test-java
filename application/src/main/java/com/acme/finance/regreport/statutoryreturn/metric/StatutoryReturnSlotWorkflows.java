package com.acme.finance.regreport.statutoryreturn.metric;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnSlotWorkflows {
    private StatutoryReturnSlotWorkflows() {}

    public static StatutoryReturnSlotManager newStatutoryReturnSlotManager(StatutoryReturnSlotStore store, Clock clock) {
        return new StatutoryReturnSlotManager(
                store,
                StatutoryReturnSlotRules.defaultStatutoryReturnSlotValidator(),
                clock,
                new ArrayList<>());
    }
}
