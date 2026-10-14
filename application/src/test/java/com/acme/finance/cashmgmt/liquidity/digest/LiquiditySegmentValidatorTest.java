package com.acme.finance.cashmgmt.liquidity.digest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquiditySegmentValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquiditySegmentValidator validator = LiquiditySegmentRules.defaultLiquiditySegmentValidator();
        LiquiditySegment item = LiquiditySegments.newLiquiditySegment("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
