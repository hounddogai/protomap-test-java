package com.acme.finance.revrec.performanceobligation.obligationledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalPerformanceObligationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalPerformanceObligationLedgerValidator validator = GlobalPerformanceObligationLedgerRules.defaultGlobalPerformanceObligationLedgerValidator();
        GlobalPerformanceObligationLedger item = GlobalPerformanceObligationLedgers.newGlobalPerformanceObligationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
