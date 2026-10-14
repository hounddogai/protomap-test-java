package com.acme.finance.leasing.rightofuse.exception;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class LenientRightOfUseSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        LenientRightOfUseSlotEngine engine = LenientRightOfUseSlotEngines.defaultLenientRightOfUseSlotEngine(Flags.newRegistry());
        LenientRightOfUseSlot item = LenientRightOfUseSlots.newLenientRightOfUseSlot("code-558", "title-917");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
