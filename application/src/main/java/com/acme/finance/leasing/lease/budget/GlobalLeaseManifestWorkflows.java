package com.acme.finance.leasing.lease.budget;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class GlobalLeaseManifestWorkflows {
    private GlobalLeaseManifestWorkflows() {}

    public static GlobalLeaseManifestWorkflow newGlobalLeaseManifestWorkflow(GlobalLeaseManifestStore store, Clock clock) {
        return new GlobalLeaseManifestWorkflow(
                store,
                GlobalLeaseManifestRules.defaultGlobalLeaseManifestValidator(),
                clock,
                new ArrayList<>());
    }
}
