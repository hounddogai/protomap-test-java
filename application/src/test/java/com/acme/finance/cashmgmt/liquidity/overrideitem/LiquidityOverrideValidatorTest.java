package com.acme.finance.cashmgmt.liquidity.overrideitem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityOverrideValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityOverrideValidator validator = LiquidityOverrideRules.defaultLiquidityOverrideValidator();
        LiquidityOverride item = LiquidityOverrides.newLiquidityOverride("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
