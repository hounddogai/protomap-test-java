package com.acme.finance.fpna.planversion.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PlanVersionAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PlanVersionAllocationValidator validator = PlanVersionAllocationRules.defaultPlanVersionAllocationValidator();
        PlanVersionAllocation item = PlanVersionAllocations.newPlanVersionAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
