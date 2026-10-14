package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class LeaseExceptionWorkflows {
    private LeaseExceptionWorkflows() {}

    public static LeaseExceptionCoordinator newLeaseExceptionCoordinator(LeaseExceptionStore store, Clock clock, Registry flags) {
        return new LeaseExceptionCoordinator(
                store,
                LeaseExceptionRules.defaultLeaseExceptionValidator(),
                clock,
                new ArrayList<>(),
                LeaseExceptionEngines.defaultLeaseExceptionEngine(flags));
    }
}
