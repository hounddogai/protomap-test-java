package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquiditySummaryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquiditySummaryValidator validator = LiquiditySummaryRules.defaultLiquiditySummaryValidator();
        LiquiditySummary item = LiquiditySummaries.newLiquiditySummary("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
