package com.acme.finance.closeops.reconciliation.group;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ReconciliationManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ReconciliationManifestEngine engine = ReconciliationManifestEngines.defaultReconciliationManifestEngine();
        ReconciliationManifest item = ReconciliationManifests.newReconciliationManifest("code-371", "title-799");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
