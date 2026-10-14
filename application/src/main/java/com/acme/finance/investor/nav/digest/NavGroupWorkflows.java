package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavGroupWorkflows {
    private NavGroupWorkflows() {}

    public static NavGroupCoordinator newNavGroupCoordinator(NavGroupStore store, Clock clock) {
        return new NavGroupCoordinator(store, NavGroupRules.defaultNavGroupValidator(), clock, new ArrayList<>());
    }
}
