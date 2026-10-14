package com.acme.finance.closeops.periodclose.agreement;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class PendingPeriodCloseClaimWorkflows {
    private PendingPeriodCloseClaimWorkflows() {}

    public static PendingPeriodCloseClaimCoordinator newPendingPeriodCloseClaimCoordinator(PendingPeriodCloseClaimStore store, Clock clock, Registry flags) {
        return new PendingPeriodCloseClaimCoordinator(
                store,
                PendingPeriodCloseClaimRules.defaultPendingPeriodCloseClaimValidator(),
                clock,
                new ArrayList<>(),
                PendingPeriodCloseClaimEngines.defaultPendingPeriodCloseClaimEngine(flags));
    }
}
