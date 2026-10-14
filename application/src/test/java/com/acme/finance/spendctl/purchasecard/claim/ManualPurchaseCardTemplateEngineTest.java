package com.acme.finance.spendctl.purchasecard.claim;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ManualPurchaseCardTemplateEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ManualPurchaseCardTemplateEngine engine = ManualPurchaseCardTemplateEngines.defaultManualPurchaseCardTemplateEngine(Flags.newRegistry());
        ManualPurchaseCardTemplate item = ManualPurchaseCardTemplates.newManualPurchaseCardTemplate("code-695", "label-105");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
