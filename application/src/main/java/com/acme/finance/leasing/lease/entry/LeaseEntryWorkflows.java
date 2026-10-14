package com.acme.finance.leasing.lease.entry;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class LeaseEntryWorkflows {
    private LeaseEntryWorkflows() {}

    public static LeaseEntryWorkflow newLeaseEntryWorkflow(LeaseEntryStore store, Clock clock) {
        return new LeaseEntryWorkflow(store, LeaseEntryRules.defaultLeaseEntryValidator(), clock, new ArrayList<>());
    }
}
