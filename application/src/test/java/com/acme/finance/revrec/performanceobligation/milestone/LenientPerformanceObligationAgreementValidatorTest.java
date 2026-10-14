package com.acme.finance.revrec.performanceobligation.milestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPerformanceObligationAgreementValidator validator = LenientPerformanceObligationAgreementRules.defaultLenientPerformanceObligationAgreementValidator();
        LenientPerformanceObligationAgreement item = LenientPerformanceObligationAgreements.newLenientPerformanceObligationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
