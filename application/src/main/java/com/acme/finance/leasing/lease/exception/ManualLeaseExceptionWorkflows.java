package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class ManualLeaseExceptionWorkflows {
    private ManualLeaseExceptionWorkflows() {}

    public static ManualLeaseExceptionManager newManualLeaseExceptionManager(ManualLeaseExceptionStore store, Clock clock, Registry flags) {
        return new ManualLeaseExceptionManager(
                store,
                ManualLeaseExceptionRules.defaultManualLeaseExceptionValidator(),
                clock,
                new ArrayList<>(),
                ManualLeaseExceptionEngines.defaultManualLeaseExceptionEngine(flags));
    }
}
