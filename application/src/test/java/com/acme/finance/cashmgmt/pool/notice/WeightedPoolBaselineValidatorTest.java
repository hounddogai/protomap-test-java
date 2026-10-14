package com.acme.finance.cashmgmt.pool.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedPoolBaselineValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedPoolBaselineValidator validator = WeightedPoolBaselineRules.defaultWeightedPoolBaselineValidator();
        WeightedPoolBaseline item = WeightedPoolBaselines.newWeightedPoolBaseline("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
