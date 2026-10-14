package com.acme.finance.spendctl.vendorspend.adjustment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendAdjustmentEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendAdjustmentEngine engine = VendorSpendAdjustmentEngines.defaultVendorSpendAdjustmentEngine(Flags.newRegistry());
        VendorSpendAdjustment item = VendorSpendAdjustments.newVendorSpendAdjustment("code-321", "title-272");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
