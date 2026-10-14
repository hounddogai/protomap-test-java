package com.acme.finance.leasing.lease.notice;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseOverrideWorkflows {
    private LeaseOverrideWorkflows() {}

    public static LeaseOverrideService newLeaseOverrideService(LeaseOverrideStore store, Clock clock, Registry flags) {
        return new LeaseOverrideService(
                store,
                LeaseOverrideRules.defaultLeaseOverrideValidator(),
                clock,
                new ArrayList<>(),
                LeaseOverrideEngines.defaultLeaseOverrideEngine(flags));
    }
}
