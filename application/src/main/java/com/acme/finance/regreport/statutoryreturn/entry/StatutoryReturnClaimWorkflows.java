package com.acme.finance.regreport.statutoryreturn.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnClaimWorkflows {
    private StatutoryReturnClaimWorkflows() {}

    public static StatutoryReturnClaimManager newStatutoryReturnClaimManager(StatutoryReturnClaimStore store, Clock clock) {
        return new StatutoryReturnClaimManager(
                store,
                StatutoryReturnClaimRules.defaultStatutoryReturnClaimValidator(),
                clock,
                new ArrayList<>(),
                StatutoryReturnClaimEngines.defaultStatutoryReturnClaimEngine());
    }
}
