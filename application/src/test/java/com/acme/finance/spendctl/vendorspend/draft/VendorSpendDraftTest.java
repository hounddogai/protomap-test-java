package com.acme.finance.spendctl.vendorspend.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendDraftTest {
    @Test
    void startsInNew() {
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("code-800", "title-397");
        assertEquals(VendorSpendDraftStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToQueued() {
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("code-800", "title-397");
        try {
            item.moveTo(VendorSpendDraftStatus.QUEUED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendDraftStatus.QUEUED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendDraft item = VendorSpendDrafts.newVendorSpendDraft("code-800", "title-397");
        item.setStatus(VendorSpendDraftStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendDraftStatus.NEW), "move");
    }
}
