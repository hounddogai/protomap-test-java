package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class TieredAmortizationAuditWorkflows {
    private TieredAmortizationAuditWorkflows() {}

    public static TieredAmortizationAuditCoordinator newTieredAmortizationAuditCoordinator(TieredAmortizationAuditStore store, Clock clock) {
        return new TieredAmortizationAuditCoordinator(
                store,
                TieredAmortizationAuditRules.defaultTieredAmortizationAuditValidator(),
                clock,
                new ArrayList<>(),
                TieredAmortizationAuditEngines.defaultTieredAmortizationAuditEngine());
    }
}
