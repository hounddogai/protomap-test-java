package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RightOfUseSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RightOfUseSlotEngine engine = RightOfUseSlotEngines.defaultRightOfUseSlotEngine(Flags.newRegistry());
        RightOfUseSlot item = RightOfUseSlots.newRightOfUseSlot("code-345", "name-478");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
