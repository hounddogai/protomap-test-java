package com.acme.finance.credit.creditline.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingCreditLineBundleWorkflows {
    private RollingCreditLineBundleWorkflows() {}

    public static RollingCreditLineBundleDesk newRollingCreditLineBundleDesk(RollingCreditLineBundleStore store, Clock clock, Registry flags) {
        return new RollingCreditLineBundleDesk(
                store,
                RollingCreditLineBundleRules.defaultRollingCreditLineBundleValidator(),
                clock,
                new ArrayList<>(),
                RollingCreditLineBundleEngines.defaultRollingCreditLineBundleEngine(flags));
    }
}
