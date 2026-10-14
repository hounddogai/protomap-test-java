package com.acme.finance.spendctl.vendorspend.reservation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class PrimaryVendorSpendRollupEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        PrimaryVendorSpendRollupEngine engine = PrimaryVendorSpendRollupEngines.defaultPrimaryVendorSpendRollupEngine(Flags.newRegistry());
        PrimaryVendorSpendRollup item = PrimaryVendorSpendRollups.newPrimaryVendorSpendRollup("code-524", "label-115");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
