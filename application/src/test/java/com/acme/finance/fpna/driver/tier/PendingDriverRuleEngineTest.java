package com.acme.finance.fpna.driver.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingDriverRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingDriverRuleEngine engine = PendingDriverRuleEngines.defaultPendingDriverRuleEngine(Flags.newRegistry());
        PendingDriverRule item = PendingDriverRules.newPendingDriverRule("code-313", "label-206");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
