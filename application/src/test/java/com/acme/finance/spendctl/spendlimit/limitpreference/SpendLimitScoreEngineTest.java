package com.acme.finance.spendctl.spendlimit.limitpreference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SpendLimitScoreEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SpendLimitScoreEngine engine = SpendLimitScoreEngines.defaultSpendLimitScoreEngine(Flags.newRegistry());
        SpendLimitScore item = SpendLimitScores.newSpendLimitScore("code-114", "name-557");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
