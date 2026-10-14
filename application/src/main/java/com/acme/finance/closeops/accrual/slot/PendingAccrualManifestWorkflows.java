package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingAccrualManifestWorkflows {
    private PendingAccrualManifestWorkflows() {}

    public static PendingAccrualManifestCoordinator newPendingAccrualManifestCoordinator(PendingAccrualManifestStore store, Clock clock, Registry flags) {
        return new PendingAccrualManifestCoordinator(
                store,
                PendingAccrualManifestRules.defaultPendingAccrualManifestValidator(),
                clock,
                new ArrayList<>(),
                PendingAccrualManifestEngines.defaultPendingAccrualManifestEngine(flags));
    }
}
