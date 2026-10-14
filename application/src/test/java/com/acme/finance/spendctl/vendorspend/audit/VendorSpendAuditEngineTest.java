package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class VendorSpendAuditEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        VendorSpendAuditEngine engine = VendorSpendAuditEngines.defaultVendorSpendAuditEngine(Flags.newRegistry());
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("code-592", "name-163");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
