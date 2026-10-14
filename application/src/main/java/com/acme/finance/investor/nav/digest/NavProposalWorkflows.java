package com.acme.finance.investor.nav.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class NavProposalWorkflows {
    private NavProposalWorkflows() {}

    public static NavProposalDesk newNavProposalDesk(NavProposalStore store, Clock clock) {
        return new NavProposalDesk(store, NavProposalRules.defaultNavProposalValidator(), clock, new ArrayList<>());
    }
}
