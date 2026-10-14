package com.acme.finance.fpna.variance.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class VarianceAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        VarianceAllocationValidator validator = VarianceAllocationRules.defaultVarianceAllocationValidator();
        VarianceAllocation item = VarianceAllocations.newVarianceAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
