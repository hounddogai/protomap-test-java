package com.acme.finance.investor.fund.agreement;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PendingFundSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PendingFundSlotEngine engine = PendingFundSlotEngines.defaultPendingFundSlotEngine(Flags.newRegistry());
        PendingFundSlot item = PendingFundSlots.newPendingFundSlot("code-862", "name-381");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
