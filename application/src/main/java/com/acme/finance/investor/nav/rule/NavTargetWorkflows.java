package com.acme.finance.investor.nav.rule;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavTargetWorkflows {
    private NavTargetWorkflows() {}

    public static NavTargetCoordinator newNavTargetCoordinator(NavTargetStore store, Clock clock) {
        return new NavTargetCoordinator(store, NavTargetRules.defaultNavTargetValidator(), clock, new ArrayList<>());
    }
}
