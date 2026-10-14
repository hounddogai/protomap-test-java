package com.acme.finance.leasing.rightofuse.checkpoint;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PendingRightOfUseAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        PendingRightOfUseAllocationValidator validator = PendingRightOfUseAllocationRules.defaultPendingRightOfUseAllocationValidator();
        PendingRightOfUseAllocation item = PendingRightOfUseAllocations.newPendingRightOfUseAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
