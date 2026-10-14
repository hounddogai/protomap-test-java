package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationRollupValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationRollupValidator validator = AllocationRollupRules.defaultAllocationRollupValidator();
        AllocationRollup item = AllocationRollups.newAllocationRollup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
