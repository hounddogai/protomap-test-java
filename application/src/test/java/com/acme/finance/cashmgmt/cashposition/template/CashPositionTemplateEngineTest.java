package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CashPositionTemplateEngine engine = CashPositionTemplateEngines.defaultCashPositionTemplateEngine();
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
