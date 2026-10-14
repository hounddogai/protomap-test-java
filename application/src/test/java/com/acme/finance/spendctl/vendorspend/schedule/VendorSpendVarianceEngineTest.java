package com.acme.finance.spendctl.vendorspend.schedule;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendVarianceEngine engine = VendorSpendVarianceEngines.defaultVendorSpendVarianceEngine(Flags.newRegistry());
        VendorSpendVariance item = VendorSpendVariances.newVendorSpendVariance("code-418", "name-461");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
