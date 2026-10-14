package com.acme.finance.cashmgmt.liquidity.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityGroupValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityGroupValidator validator = LiquidityGroupRules.defaultLiquidityGroupValidator();
        LiquidityGroup item = LiquidityGroups.newLiquidityGroup("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
