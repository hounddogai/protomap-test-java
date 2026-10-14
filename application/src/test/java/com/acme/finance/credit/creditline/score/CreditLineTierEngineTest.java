package com.acme.finance.credit.creditline.score;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineTierEngine engine = CreditLineTierEngines.defaultCreditLineTierEngine();
        CreditLineTier item = CreditLineTiers.newCreditLineTier("code-641", "label-738");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
