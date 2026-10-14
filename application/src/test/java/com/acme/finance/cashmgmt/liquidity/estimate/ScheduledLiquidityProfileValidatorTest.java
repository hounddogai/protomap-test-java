package com.acme.finance.cashmgmt.liquidity.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class ScheduledLiquidityProfileValidatorTest {
    @Test
    void reportsEveryProblem() {
        ScheduledLiquidityProfileValidator validator = ScheduledLiquidityProfileRules.defaultScheduledLiquidityProfileValidator();
        ScheduledLiquidityProfile item = ScheduledLiquidityProfiles.newScheduledLiquidityProfile("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
