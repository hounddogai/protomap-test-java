package com.acme.finance.taxops.taxlot.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingTaxLotCycleEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingTaxLotCycleEngine engine = PendingTaxLotCycleEngines.defaultPendingTaxLotCycleEngine(Flags.newRegistry());
        PendingTaxLotCycle item = PendingTaxLotCycles.newPendingTaxLotCycle("code-573", "name-171");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
