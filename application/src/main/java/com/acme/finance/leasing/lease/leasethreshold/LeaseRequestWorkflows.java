package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseRequestWorkflows {
    private LeaseRequestWorkflows() {}

    public static LeaseRequestWorkflow newLeaseRequestWorkflow(LeaseRequestStore store, Clock clock, Registry flags) {
        return new LeaseRequestWorkflow(
                store,
                LeaseRequestRules.defaultLeaseRequestValidator(),
                clock,
                new ArrayList<>(),
                LeaseRequestEngines.defaultLeaseRequestEngine(flags));
    }
}
