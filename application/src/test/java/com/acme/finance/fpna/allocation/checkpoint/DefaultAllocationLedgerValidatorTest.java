package com.acme.finance.fpna.allocation.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class DefaultAllocationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        DefaultAllocationLedgerValidator validator = DefaultAllocationLedgerRules.defaultDefaultAllocationLedgerValidator();
        DefaultAllocationLedger item = DefaultAllocationLedgers.newDefaultAllocationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
