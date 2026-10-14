package com.acme.finance.spendctl.vendorspend.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class VendorSpendReviewTest {
    @Test
    void startsInOpen() {
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("code-898", "label-673");
        assertEquals(VendorSpendReviewStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("code-898", "label-673");
        try {
            item.moveTo(VendorSpendReviewStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(VendorSpendReviewStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        VendorSpendReview item = VendorSpendReviews.newVendorSpendReview("code-898", "label-673");
        item.setStatus(VendorSpendReviewStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(VendorSpendReviewStatus.OPEN), "move");
    }
}
