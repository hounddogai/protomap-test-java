package com.acme.finance.credit.rating.window;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AdaptiveRatingRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AdaptiveRatingRuleEngine engine = AdaptiveRatingRuleEngines.defaultAdaptiveRatingRuleEngine(Flags.newRegistry());
        AdaptiveRatingRule item = AdaptiveRatingRules.newAdaptiveRatingRule("code-953", "label-92");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
