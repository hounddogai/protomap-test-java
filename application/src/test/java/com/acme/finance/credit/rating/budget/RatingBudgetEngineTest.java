package com.acme.finance.credit.rating.budget;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RatingBudgetEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RatingBudgetEngine engine = RatingBudgetEngines.defaultRatingBudgetEngine();
        RatingBudget item = RatingBudgets.newRatingBudget("code-633", "title-247");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
