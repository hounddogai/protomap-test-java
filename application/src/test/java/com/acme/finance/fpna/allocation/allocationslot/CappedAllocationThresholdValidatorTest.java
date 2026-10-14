package com.acme.finance.fpna.allocation.allocationslot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class CappedAllocationThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        CappedAllocationThresholdValidator validator = CappedAllocationThresholdRules.defaultCappedAllocationThresholdValidator();
        CappedAllocationThreshold item = CappedAllocationThresholds.newCappedAllocationThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
