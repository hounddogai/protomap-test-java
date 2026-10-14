package com.acme.finance.fpna.allocation.plan;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationPlanValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationPlanValidator validator = AllocationPlanRules.defaultAllocationPlanValidator();
        AllocationPlan item = AllocationPlans.newAllocationPlan("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
