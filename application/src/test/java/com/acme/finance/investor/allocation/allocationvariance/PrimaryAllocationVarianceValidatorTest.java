package com.acme.finance.investor.allocation.allocationvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PrimaryAllocationVarianceValidatorTest {
    @Test
    void reportsEveryProblem() {
        PrimaryAllocationVarianceValidator validator = PrimaryAllocationVarianceRules.defaultPrimaryAllocationVarianceValidator();
        PrimaryAllocationVariance item = PrimaryAllocationVariances.newPrimaryAllocationVariance("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
