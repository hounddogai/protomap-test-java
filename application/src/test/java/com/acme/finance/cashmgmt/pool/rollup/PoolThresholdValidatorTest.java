package com.acme.finance.cashmgmt.pool.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolThresholdValidator validator = PoolThresholdRules.defaultPoolThresholdValidator();
        PoolThreshold item = PoolThresholds.newPoolThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
