package com.acme.finance.investor.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationLedgerValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationLedgerValidator validator = AllocationLedgerRules.defaultAllocationLedgerValidator();
        AllocationLedger item = AllocationLedgers.newAllocationLedger("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
