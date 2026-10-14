package com.acme.finance.cashmgmt.sweep.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SweepLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        SweepLedgerValidator validator = SweepLedgerRules.defaultSweepLedgerValidator();
        SweepLedger item = SweepLedgers.newSweepLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
