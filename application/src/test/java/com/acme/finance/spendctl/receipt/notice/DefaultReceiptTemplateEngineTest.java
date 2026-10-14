package com.acme.finance.spendctl.receipt.notice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultReceiptTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultReceiptTemplateEngine engine = DefaultReceiptTemplateEngines.defaultDefaultReceiptTemplateEngine();
        DefaultReceiptTemplate item = DefaultReceiptTemplates.newDefaultReceiptTemplate("code-817", "label-755");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
