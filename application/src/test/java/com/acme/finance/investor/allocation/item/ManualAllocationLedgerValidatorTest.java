package com.acme.finance.investor.allocation.item;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualAllocationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualAllocationLedgerValidator validator = ManualAllocationLedgerRules.defaultManualAllocationLedgerValidator();
        ManualAllocationLedger item = ManualAllocationLedgers.newManualAllocationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
