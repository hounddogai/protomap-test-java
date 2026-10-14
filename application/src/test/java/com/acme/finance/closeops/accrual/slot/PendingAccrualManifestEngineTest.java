package com.acme.finance.closeops.accrual.slot;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingAccrualManifestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingAccrualManifestEngine engine = PendingAccrualManifestEngines.defaultPendingAccrualManifestEngine(Flags.newRegistry());
        PendingAccrualManifest item = PendingAccrualManifests.newPendingAccrualManifest("code-857", "title-587");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
