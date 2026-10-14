package com.acme.finance.leasing.lease.threshold;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseQuotaWorkflows {
    private LeaseQuotaWorkflows() {}

    public static LeaseQuotaWorkflow newLeaseQuotaWorkflow(LeaseQuotaStore store, Clock clock, Registry flags) {
        return new LeaseQuotaWorkflow(
                store,
                LeaseQuotaRules.defaultLeaseQuotaValidator(),
                clock,
                new ArrayList<>(),
                LeaseQuotaEngines.defaultLeaseQuotaEngine(flags));
    }
}
