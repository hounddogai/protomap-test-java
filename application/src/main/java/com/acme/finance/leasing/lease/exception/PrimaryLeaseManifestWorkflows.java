package com.acme.finance.leasing.lease.exception;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PrimaryLeaseManifestWorkflows {
    private PrimaryLeaseManifestWorkflows() {}

    public static PrimaryLeaseManifestDesk newPrimaryLeaseManifestDesk(PrimaryLeaseManifestStore store, Clock clock, Registry flags) {
        return new PrimaryLeaseManifestDesk(
                store,
                PrimaryLeaseManifestRules.defaultPrimaryLeaseManifestValidator(),
                clock,
                new ArrayList<>(),
                PrimaryLeaseManifestEngines.defaultPrimaryLeaseManifestEngine(flags));
    }
}
