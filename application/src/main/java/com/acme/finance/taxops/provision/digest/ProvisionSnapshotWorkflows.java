package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class ProvisionSnapshotWorkflows {
    private ProvisionSnapshotWorkflows() {}

    public static ProvisionSnapshotService newProvisionSnapshotService(ProvisionSnapshotStore store, Clock clock) {
        return new ProvisionSnapshotService(
                store,
                ProvisionSnapshotRules.defaultProvisionSnapshotValidator(),
                clock,
                new ArrayList<>());
    }
}
