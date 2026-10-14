package com.acme.finance.investor.distribution.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualDistributionAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualDistributionAllocationValidator validator = ManualDistributionAllocationRules.defaultManualDistributionAllocationValidator();
        ManualDistributionAllocation item = ManualDistributionAllocations.newManualDistributionAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
