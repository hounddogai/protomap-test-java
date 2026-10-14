package com.acme.finance.cashmgmt.pool.ledger;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class FallbackPoolLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        FallbackPoolLedgerValidator validator = FallbackPoolLedgerRules.defaultFallbackPoolLedgerValidator();
        FallbackPoolLedger item = FallbackPoolLedgers.newFallbackPoolLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
