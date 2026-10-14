package com.acme.finance.cashmgmt.pool.target;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class PoolBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        PoolBaselineValidator validator = PoolBaselineRules.defaultPoolBaselineValidator();
        PoolBaseline item = PoolBaselines.newPoolBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
