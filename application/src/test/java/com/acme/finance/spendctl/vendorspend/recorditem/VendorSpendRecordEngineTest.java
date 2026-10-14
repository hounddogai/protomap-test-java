package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendRecordEngine engine = VendorSpendRecordEngines.defaultVendorSpendRecordEngine(Flags.newRegistry());
        VendorSpendRecord item = VendorSpendRecords.newVendorSpendRecord("code-180", "title-661");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
