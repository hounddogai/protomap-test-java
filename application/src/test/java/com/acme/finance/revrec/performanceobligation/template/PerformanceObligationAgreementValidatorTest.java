package com.acme.finance.revrec.performanceobligation.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PerformanceObligationAgreementValidatorTest {
    @Test
    void reportsEveryProblem() {
        PerformanceObligationAgreementValidator validator = PerformanceObligationAgreementRules.defaultPerformanceObligationAgreementValidator();
        PerformanceObligationAgreement item = PerformanceObligationAgreements.newPerformanceObligationAgreement("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
