package com.acme.finance.spendctl.vendorspend.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendProposalTest {
    @Test
    void startsInProposed() {
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("code-777", "title-394");
        assertEquals(VendorSpendProposalStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("code-777", "title-394");
        try {
            item.moveTo(VendorSpendProposalStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendProposalStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        VendorSpendProposal item = VendorSpendProposals.newVendorSpendProposal("code-777", "title-394");
        item.setStatus(VendorSpendProposalStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendProposalStatus.PROPOSED), "move");
    }
}
