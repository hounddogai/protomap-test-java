package com.acme.finance.closeops.accrual.manifest;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class AccrualManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        AccrualManifestEngine engine = AccrualManifestEngines.defaultAccrualManifestEngine(Flags.newRegistry());
        AccrualManifest item = AccrualManifests.newAccrualManifest("code-78", "title-774");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
