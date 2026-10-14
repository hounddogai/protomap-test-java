package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class StrictStatutoryReturnDraftWorkflows {
    private StrictStatutoryReturnDraftWorkflows() {}

    public static StrictStatutoryReturnDraftCoordinator newStrictStatutoryReturnDraftCoordinator(StrictStatutoryReturnDraftStore store, Clock clock) {
        return new StrictStatutoryReturnDraftCoordinator(
                store,
                StrictStatutoryReturnDraftRules.defaultStrictStatutoryReturnDraftValidator(),
                clock,
                new ArrayList<>());
    }
}
