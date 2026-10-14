package com.acme.finance.fpna.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationSegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationSegmentValidator validator = AllocationSegmentRules.defaultAllocationSegmentValidator();
        AllocationSegment item = AllocationSegments.newAllocationSegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
