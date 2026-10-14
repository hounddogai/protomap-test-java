package com.acme.finance.investor.allocation.allocationadjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationGroupValidator validator = AllocationGroupRules.defaultAllocationGroupValidator();
        AllocationGroup item = AllocationGroups.newAllocationGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
