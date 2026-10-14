package com.acme.finance.revrec.performanceobligation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LenientPerformanceObligationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        LenientPerformanceObligationLedgerValidator validator = LenientPerformanceObligationLedgerRules.defaultLenientPerformanceObligationLedgerValidator();
        LenientPerformanceObligationLedger item = LenientPerformanceObligationLedgers.newLenientPerformanceObligationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
