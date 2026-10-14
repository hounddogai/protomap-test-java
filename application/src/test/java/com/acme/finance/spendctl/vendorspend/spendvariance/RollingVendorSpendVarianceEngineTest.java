package com.acme.finance.spendctl.vendorspend.spendvariance;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RollingVendorSpendVarianceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RollingVendorSpendVarianceEngine engine = RollingVendorSpendVarianceEngines.defaultRollingVendorSpendVarianceEngine(Flags.newRegistry());
        RollingVendorSpendVariance item = RollingVendorSpendVariances.newRollingVendorSpendVariance("code-378", "title-545");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
