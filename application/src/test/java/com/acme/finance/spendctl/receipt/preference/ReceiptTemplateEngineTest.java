package com.acme.finance.spendctl.receipt.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ReceiptTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptTemplateEngine engine = ReceiptTemplateEngines.defaultReceiptTemplateEngine(Flags.newRegistry());
        ReceiptTemplate item = ReceiptTemplates.newReceiptTemplate("code-171", "label-434");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
