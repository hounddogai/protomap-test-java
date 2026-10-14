package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class PendingPerformanceObligationAgreementWorkflows {
    private PendingPerformanceObligationAgreementWorkflows() {}

    public static PendingPerformanceObligationAgreementService newPendingPerformanceObligationAgreementService(PendingPerformanceObligationAgreementStore store, Clock clock) {
        return new PendingPerformanceObligationAgreementService(
                store,
                PendingPerformanceObligationAgreementRules.defaultPendingPerformanceObligationAgreementValidator(),
                clock,
                new ArrayList<>());
    }
}
