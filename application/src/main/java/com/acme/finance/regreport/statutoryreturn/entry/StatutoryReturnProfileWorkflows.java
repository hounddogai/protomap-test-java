package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnProfileWorkflows {
    private StatutoryReturnProfileWorkflows() {}

    public static StatutoryReturnProfileDesk newStatutoryReturnProfileDesk(StatutoryReturnProfileStore store, Clock clock) {
        return new StatutoryReturnProfileDesk(
                store,
                StatutoryReturnProfileRules.defaultStatutoryReturnProfileValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnProfileEngines.defaultStatutoryReturnProfileEngine());
    }
}
