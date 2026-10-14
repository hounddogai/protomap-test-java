package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class AdaptiveStatutoryReturnDraftWorkflows {
    private AdaptiveStatutoryReturnDraftWorkflows() {}

    public static AdaptiveStatutoryReturnDraftService newAdaptiveStatutoryReturnDraftService(AdaptiveStatutoryReturnDraftStore store, Clock clock, Registry flags) {
        return new AdaptiveStatutoryReturnDraftService(
                store,
                AdaptiveStatutoryReturnDraftRules.defaultAdaptiveStatutoryReturnDraftValidator(),
                clock,
                new ArrayList<>(),
                AdaptiveStatutoryReturnDraftEngines.defaultAdaptiveStatutoryReturnDraftEngine(flags));
    }
}
