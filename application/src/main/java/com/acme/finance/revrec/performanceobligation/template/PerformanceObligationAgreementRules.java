package com.acme.finance.revrec.performanceobligation.template;

import java.util.ArrayList;
import java.util.List;

public final class PerformanceObligationAgreementRules {
    private PerformanceObligationAgreementRules() {}

    public static PerformanceObligationAgreementValidator defaultPerformanceObligationAgreementValidator() {
        return new PerformanceObligationAgreementValidator(
                new ArrayList<>(List.of(
                        new PerformanceObligationAgreementAllowedLocaleRule(new ArrayList<>(List.of("regional", "capped"))),
                        new PerformanceObligationAgreementCodeLengthRule(16),
                        new PerformanceObligationAgreementRequiredOwnerIdRule("performance obligation agreement needs an entry"),
                        new PerformanceObligationAgreementOwnerIdLengthRule(80))));
    }
}
