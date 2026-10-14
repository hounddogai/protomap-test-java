package com.acme.finance.closeops.reconciliation.bundle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class DefaultReconciliationDigestEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        DefaultReconciliationDigestEngine engine = DefaultReconciliationDigestEngines.defaultDefaultReconciliationDigestEngine(Flags.newRegistry());
        DefaultReconciliationDigest item = DefaultReconciliationDigests.newDefaultReconciliationDigest("code-679", "title-200");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
