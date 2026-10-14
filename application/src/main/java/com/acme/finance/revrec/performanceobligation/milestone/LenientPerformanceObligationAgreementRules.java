package com.acme.finance.revrec.performanceobligation.milestone;

import java.util.ArrayList;
import java.util.List;

public final class LenientPerformanceObligationAgreementRules {
    private LenientPerformanceObligationAgreementRules() {}

    public static LenientPerformanceObligationAgreementValidator defaultLenientPerformanceObligationAgreementValidator() {
        return new LenientPerformanceObligationAgreementValidator(
                new ArrayList<>(List.of(
                        new LenientPerformanceObligationAgreementPinnedGuardRule(3600),
                        new LenientPerformanceObligationAgreementRevisionRangeRule(32, 80),
                        new LenientPerformanceObligationAgreementCodeLengthRule(1000))));
    }
}
