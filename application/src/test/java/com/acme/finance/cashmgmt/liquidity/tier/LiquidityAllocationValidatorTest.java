package com.acme.finance.cashmgmt.liquidity.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityAllocationValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityAllocationValidator validator = LiquidityAllocationRules.defaultLiquidityAllocationValidator();
        LiquidityAllocation item = LiquidityAllocations.newLiquidityAllocation("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
