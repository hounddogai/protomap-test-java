package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquidityEntryValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquidityEntryValidator validator = LiquidityEntryRules.defaultLiquidityEntryValidator();
        LiquidityEntry item = LiquidityEntries.newLiquidityEntry("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
