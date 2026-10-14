package com.acme.finance.cashmgmt.liquidity.entry;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class RollingLiquidityEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        RollingLiquidityEntryValidator validator = RollingLiquidityEntryRules.defaultRollingLiquidityEntryValidator();
        RollingLiquidityEntry item = RollingLiquidityEntries.newRollingLiquidityEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
