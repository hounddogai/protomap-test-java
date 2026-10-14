package com.acme.finance.leasing.amortization.policy;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredAmortizationClaimWorkflows {
    private TieredAmortizationClaimWorkflows() {}

    public static TieredAmortizationClaimCoordinator newTieredAmortizationClaimCoordinator(TieredAmortizationClaimStore store, Clock clock) {
        return new TieredAmortizationClaimCoordinator(
                store,
                TieredAmortizationClaimRules.defaultTieredAmortizationClaimValidator(),
                clock,
                new ArrayList<>(),
                TieredAmortizationClaimEngines.defaultTieredAmortizationClaimEngine());
    }
}
