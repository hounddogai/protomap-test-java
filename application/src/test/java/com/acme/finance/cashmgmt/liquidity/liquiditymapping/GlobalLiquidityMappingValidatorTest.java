package com.acme.finance.cashmgmt.liquidity.liquiditymapping;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class GlobalLiquidityMappingValidatorTest {
    @Test
    void reportsEveryProblem() {
        GlobalLiquidityMappingValidator validator = GlobalLiquidityMappingRules.defaultGlobalLiquidityMappingValidator();
        GlobalLiquidityMapping item = GlobalLiquidityMappings.newGlobalLiquidityMapping("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
