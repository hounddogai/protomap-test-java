package com.acme.finance.revrec.deferral.window;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class DeferralWindowWorkflows {
    private DeferralWindowWorkflows() {}

    public static DeferralWindowCoordinator newDeferralWindowCoordinator(DeferralWindowStore store, Clock clock, Registry flags) {
        return new DeferralWindowCoordinator(
                store,
                DeferralWindowRules.defaultDeferralWindowValidator(),
                clock,
                new ArrayList<>(),
                DeferralWindowEngines.defaultDeferralWindowEngine(flags));
    }
}
