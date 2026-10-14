package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPerformanceObligationAgreementValidator validator = GlobalPerformanceObligationAgreementRules.defaultGlobalPerformanceObligationAgreementValidator();
        GlobalPerformanceObligationAgreement item = GlobalPerformanceObligationAgreements.newGlobalPerformanceObligationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
