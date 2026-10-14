package com.acme.finance.investor.nav.checkpoint;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavWindowWorkflows {
    private NavWindowWorkflows() {}

    public static NavWindowService newNavWindowService(NavWindowStore store, Clock clock) {
        return new NavWindowService(store, NavWindowRules.defaultNavWindowValidator(), clock, new ArrayList<>());
    }
}
