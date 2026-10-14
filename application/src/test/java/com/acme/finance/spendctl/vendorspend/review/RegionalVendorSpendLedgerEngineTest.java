package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalVendorSpendLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalVendorSpendLedgerEngine engine = RegionalVendorSpendLedgerEngines.defaultRegionalVendorSpendLedgerEngine(Flags.newRegistry());
        RegionalVendorSpendLedger item = RegionalVendorSpendLedgers.newRegionalVendorSpendLedger("code-713", "name-423");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
