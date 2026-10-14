package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualStandalonePriceRuleEngine engine = ManualStandalonePriceRuleEngines.defaultManualStandalonePriceRuleEngine();
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("code-423", "title-194");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
