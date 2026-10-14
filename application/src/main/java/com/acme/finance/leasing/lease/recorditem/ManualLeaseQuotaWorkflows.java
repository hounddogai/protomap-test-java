package com.acme.finance.leasing.lease.recorditem;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ManualLeaseQuotaWorkflows {
    private ManualLeaseQuotaWorkflows() {}

    public static ManualLeaseQuotaManager newManualLeaseQuotaManager(ManualLeaseQuotaStore store, Clock clock) {
        return new ManualLeaseQuotaManager(
                store,
                ManualLeaseQuotaRules.defaultManualLeaseQuotaValidator(),
                clock,
                new ArrayList<>(),
                ManualLeaseQuotaEngines.defaultManualLeaseQuotaEngine());
    }
}
