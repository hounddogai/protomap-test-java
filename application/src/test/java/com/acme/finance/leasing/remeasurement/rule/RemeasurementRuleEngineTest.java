package com.acme.finance.leasing.remeasurement.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RemeasurementRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RemeasurementRuleEngine engine = RemeasurementRuleEngines.defaultRemeasurementRuleEngine(Flags.newRegistry());
        RemeasurementRule item = RemeasurementRules.newRemeasurementRule("code-411", "title-518");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
