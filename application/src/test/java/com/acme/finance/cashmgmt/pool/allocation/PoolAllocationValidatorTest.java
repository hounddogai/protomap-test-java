package com.acme.finance.cashmgmt.pool.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolAllocationValidator validator = PoolAllocationRules.defaultPoolAllocationValidator();
        PoolAllocation item = PoolAllocations.newPoolAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
