package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnRequestWorkflows {
    private StatutoryReturnRequestWorkflows() {}

    public static StatutoryReturnRequestDesk newStatutoryReturnRequestDesk(StatutoryReturnRequestStore store, Clock clock) {
        return new StatutoryReturnRequestDesk(
                store,
                StatutoryReturnRequestRules.defaultStatutoryReturnRequestValidator(),
                clock,
                new ArrayList<>());
    }
}
