package com.acme.finance.credit.rating.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingRuleEngine engine = RatingRuleEngines.defaultRatingRuleEngine();
        RatingRule item = RatingRules.newRatingRule("code-851", "name-875");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
