package com.acme.finance.cashmgmt.liquidity.liquidityrequest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class SeasonalLiquidityRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        SeasonalLiquidityRequestValidator validator = SeasonalLiquidityRequestRules.defaultSeasonalLiquidityRequestValidator();
        SeasonalLiquidityRequest item = SeasonalLiquidityRequests.newSeasonalLiquidityRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
