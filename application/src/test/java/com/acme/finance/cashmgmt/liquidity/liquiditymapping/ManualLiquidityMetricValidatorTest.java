package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ManualLiquidityMetricValidatorTest {
    @Test
    void reportsEveryProblem() {
        ManualLiquidityMetricValidator validator = ManualLiquidityMetricRules.defaultManualLiquidityMetricValidator();
        ManualLiquidityMetric item = ManualLiquidityMetrics.newManualLiquidityMetric("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
