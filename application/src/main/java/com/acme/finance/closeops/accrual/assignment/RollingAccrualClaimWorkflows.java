package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class RollingAccrualClaimWorkflows {
    private RollingAccrualClaimWorkflows() {}

    public static RollingAccrualClaimManager newRollingAccrualClaimManager(RollingAccrualClaimStore store, Clock clock) {
        return new RollingAccrualClaimManager(
                store,
                RollingAccrualClaimRules.defaultRollingAccrualClaimValidator(),
                clock,
                new ArrayList<>(),
                RollingAccrualClaimEngines.defaultRollingAccrualClaimEngine());
    }
}
