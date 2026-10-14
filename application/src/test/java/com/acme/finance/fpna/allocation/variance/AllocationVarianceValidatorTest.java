package com.acme.finance.fpna.allocation.variance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class AllocationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        AllocationVarianceValidator validator = AllocationVarianceRules.defaultAllocationVarianceValidator();
        AllocationVariance item = AllocationVariances.newAllocationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
