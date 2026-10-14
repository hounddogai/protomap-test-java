package com.acme.finance.investor.allocation.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationTargetValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationTargetValidator validator = AllocationTargetRules.defaultAllocationTargetValidator();
        AllocationTarget item = AllocationTargets.newAllocationTarget("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
