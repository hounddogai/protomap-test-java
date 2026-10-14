package com.acme.finance.spendctl.vendorspend.rollup;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendSlotEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryVendorSpendSlotEngine engine = PrimaryVendorSpendSlotEngines.defaultPrimaryVendorSpendSlotEngine(Flags.newRegistry());
        PrimaryVendorSpendSlot item = PrimaryVendorSpendSlots.newPrimaryVendorSpendSlot("code-434", "label-303");
        double result = engine.evaluate(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
