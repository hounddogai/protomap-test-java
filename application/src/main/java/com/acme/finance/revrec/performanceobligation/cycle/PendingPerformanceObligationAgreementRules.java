package com.acme.finance.revrec.performanceobligation.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PendingPerformanceObligationAgreementRules {
    private PendingPerformanceObligationAgreementRules() {}

    public static PendingPerformanceObligationAgreementValidator defaultPendingPerformanceObligationAgreementValidator() {
        return new PendingPerformanceObligationAgreementValidator(
                new ArrayList<>(List.of(
                        new PendingPerformanceObligationAgreementWindowDaysRangeRule(1000, 1000),
                        new PendingPerformanceObligationAgreementExternalRefLengthRule(86400),
                        new PendingPerformanceObligationAgreementRatioRangeRule(8.8, 4388.4))));
    }
}
