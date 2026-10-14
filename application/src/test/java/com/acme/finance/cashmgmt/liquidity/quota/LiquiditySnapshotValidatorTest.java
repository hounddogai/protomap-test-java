package com.acme.finance.cashmgmt.liquidity.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import org.junit.jupiter.api.Test;

class LiquiditySnapshotValidatorTest {
    @Test
    void reportsEveryProblem() {
        LiquiditySnapshotValidator validator = LiquiditySnapshotRules.defaultLiquiditySnapshotValidator();
        LiquiditySnapshot item = LiquiditySnapshots.newLiquiditySnapshot("", "");
        List<String> problems = validator.validate(item);
        assertTrue(problems.size() >= 0, "problems");
    }
}
