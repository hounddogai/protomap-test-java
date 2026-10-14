package com.acme.finance.spendctl.vendorspend.recorditem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingVendorSpendBaselineTest {
    @Test
    void startsInOpen() {
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("code-327", "title-80");
        assertEquals(RollingVendorSpendBaselineStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("code-327", "title-80");
        try {
            item.moveTo(RollingVendorSpendBaselineStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingVendorSpendBaselineStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RollingVendorSpendBaseline item = RollingVendorSpendBaselines.newRollingVendorSpendBaseline("code-327", "title-80");
        item.setStatus(RollingVendorSpendBaselineStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingVendorSpendBaselineStatus.OPEN), "move");
    }
}
