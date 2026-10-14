package com.acme.finance.closeops.accrual.slot;

import com.acme.finance.kit.clock.Clock;
import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;

public final class TieredAccrualClaimWorkflows {
    private TieredAccrualClaimWorkflows() {}

    public static TieredAccrualClaimCoordinator newTieredAccrualClaimCoordinator(TieredAccrualClaimStore store, Clock clock, Registry flags) {
        return new TieredAccrualClaimCoordinator(
                store,
                TieredAccrualClaimRules.defaultTieredAccrualClaimValidator(),
                clock,
                new ArrayList<>(),
                TieredAccrualClaimEngines.defaultTieredAccrualClaimEngine(flags));
    }
}
