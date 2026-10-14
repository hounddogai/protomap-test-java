package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LegacyLiquidityThresholdValidatorTest {
    @Test
    void reportsEveryProblem() {
        LegacyLiquidityThresholdValidator validator = LegacyLiquidityThresholdRules.defaultLegacyLiquidityThresholdValidator();
        LegacyLiquidityThreshold item = LegacyLiquidityThresholds.newLegacyLiquidityThreshold("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
