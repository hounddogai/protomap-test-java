package com.acme.finance.spendctl.vendorspend.spendmilestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultVendorSpendGroupTest {
    @Test
    void startsInDraft() {
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        assertEquals(DefaultVendorSpendGroupStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        try {
            item.moveTo(DefaultVendorSpendGroupStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultVendorSpendGroupStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        DefaultVendorSpendGroup item = DefaultVendorSpendGroups.newDefaultVendorSpendGroup("code-909", "name-748");
        item.setStatus(DefaultVendorSpendGroupStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultVendorSpendGroupStatus.DRAFT), "move");
    }
}
