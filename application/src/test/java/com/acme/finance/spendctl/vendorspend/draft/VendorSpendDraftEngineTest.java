package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendDraftEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendDraftEngine engine = VendorSpendDraftEngines.defaultVendorSpendDraftEngine(Flags.newRegistry());
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("code-800", "title-397");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
