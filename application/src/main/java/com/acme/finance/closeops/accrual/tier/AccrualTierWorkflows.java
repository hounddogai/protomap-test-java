package com.acme.finance.closeops.accrual.tier;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class AccrualTierWorkflows {
    private AccrualTierWorkflows() {}

    public static AccrualTierService newAccrualTierService(AccrualTierStore store, Clock clock) {
        return new AccrualTierService(
                store,
                AccrualTierRules.defaultAccrualTierValidator(),
                clock,
                new ArrayList<>(),
                AccrualTierEngines.defaultAccrualTierEngine());
    }
}
