package com.acme.finance.revrec.performanceobligation.mapping;

import java.util.ArrayList;
import java.util.List;

public final class GlobalPerformanceObligationAgreementRules {
    private GlobalPerformanceObligationAgreementRules() {}

    public static GlobalPerformanceObligationAgreementValidator defaultGlobalPerformanceObligationAgreementValidator() {
        return new GlobalPerformanceObligationAgreementValidator(
                new ArrayList<>(List.of(
                        new GlobalPerformanceObligationAgreementRequiredLabelRule(
                                "global performance obligation agreement needs a value"),
                        new GlobalPerformanceObligationAgreementRevisionRangeRule(16, 3600),
                        new GlobalPerformanceObligationAgreementRequiredSourceRule(
                                "global performance obligation agreement needs a value"),
                        new GlobalPerformanceObligationAgreementLabelLengthRule(1000),
                        new GlobalPerformanceObligationAgreementOwnerIdLengthRule(64))));
    }
}
