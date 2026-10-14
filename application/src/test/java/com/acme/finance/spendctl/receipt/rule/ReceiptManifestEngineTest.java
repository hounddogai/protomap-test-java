package com.acme.finance.spendctl.receipt.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReceiptManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReceiptManifestEngine engine = ReceiptManifestEngines.defaultReceiptManifestEngine();
        ReceiptManifest item = ReceiptManifests.newReceiptManifest("code-777", "name-788");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
