package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class StandalonePriceAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        StandalonePriceAuditEngine engine = StandalonePriceAuditEngines.defaultStandalonePriceAuditEngine(Flags.newRegistry());
        StandalonePriceAudit item = StandalonePriceAudits.newStandalonePriceAudit("code-600", "title-700");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
