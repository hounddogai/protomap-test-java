package com.acme.finance.spendctl.vendorspend.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendAuditTest {
    @Test
    void startsInProposed() {
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("code-592", "name-163");
        assertEquals(VendorSpendAuditStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("code-592", "name-163");
        try {
            item.moveTo(VendorSpendAuditStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendAuditStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendAudit item = VendorSpendAudits.newVendorSpendAudit("code-592", "name-163");
        item.setStatus(VendorSpendAuditStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendAuditStatus.PROPOSED), "move");
    }
}
