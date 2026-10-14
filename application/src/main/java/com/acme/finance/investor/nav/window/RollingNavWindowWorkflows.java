package com.acme.finance.investor.nav.window;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingNavWindowWorkflows {
    private RollingNavWindowWorkflows() {}

    public static RollingNavWindowManager newRollingNavWindowManager(RollingNavWindowStore store, Clock clock) {
        return new RollingNavWindowManager(
                store,
                RollingNavWindowRules.defaultRollingNavWindowValidator(),
                clock,
                new ArrayList<>());
    }
}
