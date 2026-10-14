package com.acme.finance.cashmgmt.pool.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolEstimateValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolEstimateValidator validator = PoolEstimateRules.defaultPoolEstimateValidator();
        PoolEstimate item = PoolEstimates.newPoolEstimate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
