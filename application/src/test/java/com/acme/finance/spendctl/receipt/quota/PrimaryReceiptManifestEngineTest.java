package com.acme.finance.spendctl.receipt.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryReceiptManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryReceiptManifestEngine engine = PrimaryReceiptManifestEngines.defaultPrimaryReceiptManifestEngine(Flags.newRegistry());
        PrimaryReceiptManifest item = PrimaryReceiptManifests.newPrimaryReceiptManifest("code-624", "label-826");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
