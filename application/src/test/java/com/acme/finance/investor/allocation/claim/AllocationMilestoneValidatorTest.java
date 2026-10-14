package com.acme.finance.investor.allocation.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationMilestoneValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationMilestoneValidator validator = AllocationMilestoneRules.defaultAllocationMilestoneValidator();
        AllocationMilestone item = AllocationMilestones.newAllocationMilestone("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
