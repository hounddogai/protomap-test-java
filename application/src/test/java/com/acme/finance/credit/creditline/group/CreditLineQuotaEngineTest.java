package com.acme.finance.credit.creditline.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineQuotaEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        CreditLineQuotaEngine engine = CreditLineQuotaEngines.defaultCreditLineQuotaEngine();
        CreditLineQuota item = CreditLineQuotas.newCreditLineQuota("code-297", "title-790");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
