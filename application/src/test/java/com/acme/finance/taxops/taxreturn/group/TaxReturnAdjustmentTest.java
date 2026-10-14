package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnAdjustmentTest {
    @Test
    void startsInOpen() {
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("code-789", "name-617");
        assertEquals(TaxReturnAdjustmentStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("code-789", "name-617");
        try {
            item.moveTo(TaxReturnAdjustmentStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnAdjustmentStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TaxReturnAdjustment item = TaxReturnAdjustments.newTaxReturnAdjustment("code-789", "name-617");
        item.setStatus(TaxReturnAdjustmentStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnAdjustmentStatus.OPEN), "move");
    }
}
