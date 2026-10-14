package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseProposalWorkflows {
    private LeaseProposalWorkflows() {}

    public static LeaseProposalService newLeaseProposalService(LeaseProposalStore store, Clock clock, Registry flags) {
        return new LeaseProposalService(
                store,
                LeaseProposalRules.defaultLeaseProposalValidator(),
                clock,
                new ArrayList<>(),
                LeaseProposalEngines.defaultLeaseProposalEngine(flags));
    }
}
