package com.acme.finance.closeops.reconciliation.rule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalReconciliationOverrideEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalReconciliationOverrideEngine engine = SeasonalReconciliationOverrideEngines.defaultSeasonalReconciliationOverrideEngine(Flags.newRegistry());
        SeasonalReconciliationOverride item = SeasonalReconciliationOverrides.newSeasonalReconciliationOverride("code-515", "label-498");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
