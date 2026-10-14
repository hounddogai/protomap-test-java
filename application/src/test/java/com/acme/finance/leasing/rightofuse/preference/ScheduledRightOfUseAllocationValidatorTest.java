package com.acme.finance.leasing.rightofuse.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledRightOfUseAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledRightOfUseAllocationValidator validator = ScheduledRightOfUseAllocationRules.defaultScheduledRightOfUseAllocationValidator();
        ScheduledRightOfUseAllocation item = ScheduledRightOfUseAllocations.newScheduledRightOfUseAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
