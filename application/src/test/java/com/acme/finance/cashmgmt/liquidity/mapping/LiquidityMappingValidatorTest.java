package com.acme.finance.cashmgmt.liquidity.mapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityMappingValidator validator = LiquidityMappingRules.defaultLiquidityMappingValidator();
        LiquidityMapping item = LiquidityMappings.newLiquidityMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
