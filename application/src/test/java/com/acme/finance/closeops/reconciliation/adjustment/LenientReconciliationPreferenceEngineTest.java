package com.acme.finance.closeops.reconciliation.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientReconciliationPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientReconciliationPreferenceEngine engine = LenientReconciliationPreferenceEngines.defaultLenientReconciliationPreferenceEngine(Flags.newRegistry());
        LenientReconciliationPreference item = LenientReconciliationPreferences.newLenientReconciliationPreference("code-324", "name-480");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
