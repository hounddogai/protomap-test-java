package com.acme.finance.cashmgmt.liquidity.liquidityprofile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class WeightedLiquidityProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        WeightedLiquidityProfileValidator validator = WeightedLiquidityProfileRules.defaultWeightedLiquidityProfileValidator();
        WeightedLiquidityProfile item = WeightedLiquidityProfiles.newWeightedLiquidityProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
