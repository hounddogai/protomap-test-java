package com.acme.finance.regreport.statutoryreturn.draft;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StatutoryReturnDraftWorkflows {
    private StatutoryReturnDraftWorkflows() {}

    public static StatutoryReturnDraftDesk newStatutoryReturnDraftDesk(StatutoryReturnDraftStore store, Clock clock) {
        return new StatutoryReturnDraftDesk(
                store,
                StatutoryReturnDraftRules.defaultStatutoryReturnDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
