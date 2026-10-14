package com.acme.finance.spendctl.vendorspend.digest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendDigestTest {
    @Test
    void startsInNew() {
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("code-205", "label-645");
        assertEquals(VendorSpendDigestStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("code-205", "label-645");
        try {
            item.moveTo(VendorSpendDigestStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendDigestStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        VendorSpendDigest item = VendorSpendDigests.newVendorSpendDigest("code-205", "label-645");
        item.setStatus(VendorSpendDigestStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendDigestStatus.NEW), "move");
    }
}
