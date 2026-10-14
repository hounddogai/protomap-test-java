package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class RollingNavDigestWorkflows {
    private RollingNavDigestWorkflows() {}

    public static RollingNavDigestManager newRollingNavDigestManager(RollingNavDigestStore store, Clock clock, Registry flags) {
        return new RollingNavDigestManager(
                store,
                RollingNavDigestRules.defaultRollingNavDigestValidator(),
                clock,
                new ArrayList<>(),
                RollingNavDigestEngines.defaultRollingNavDigestEngine(flags));
    }
}
