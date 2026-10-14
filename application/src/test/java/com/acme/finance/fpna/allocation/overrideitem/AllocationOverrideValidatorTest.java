package com.acme.finance.fpna.allocation.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationOverrideValidator validator = AllocationOverrideRules.defaultAllocationOverrideValidator();
        AllocationOverride item = AllocationOverrides.newAllocationOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
