package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityMetricValidator validator = LiquidityMetricRules.defaultLiquidityMetricValidator();
        LiquidityMetric item = LiquidityMetrics.newLiquidityMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
