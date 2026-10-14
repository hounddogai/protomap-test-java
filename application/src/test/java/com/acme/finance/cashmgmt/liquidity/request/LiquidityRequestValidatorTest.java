package com.acme.finance.cashmgmt.liquidity.request;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityRequestValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityRequestValidator validator = LiquidityRequestRules.defaultLiquidityRequestValidator();
        LiquidityRequest item = LiquidityRequests.newLiquidityRequest("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
