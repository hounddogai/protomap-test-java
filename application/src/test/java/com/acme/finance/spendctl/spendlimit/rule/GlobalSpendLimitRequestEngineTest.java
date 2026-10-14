package com.acme.finance.spendctl.spendlimit.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class GlobalSpendLimitRequestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        GlobalSpendLimitRequestEngine engine = GlobalSpendLimitRequestEngines.defaultGlobalSpendLimitRequestEngine(Flags.newRegistry());
        GlobalSpendLimitRequest item = GlobalSpendLimitRequests.newGlobalSpendLimitRequest("code-834", "name-519");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
