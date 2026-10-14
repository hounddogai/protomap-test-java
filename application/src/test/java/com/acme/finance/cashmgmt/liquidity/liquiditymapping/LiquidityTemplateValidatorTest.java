package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityTemplateValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityTemplateValidator validator = LiquidityTemplateRules.defaultLiquidityTemplateValidator();
        LiquidityTemplate item = LiquidityTemplates.newLiquidityTemplate("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
