package com.acme.finance.investor.nav.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavBudgetWorkflows {
    private NavBudgetWorkflows() {}

    public static NavBudgetService newNavBudgetService(NavBudgetStore store, Clock clock) {
        return new NavBudgetService(store, NavBudgetRules.defaultNavBudgetValidator(), clock, new ArrayList<>());
    }
}
