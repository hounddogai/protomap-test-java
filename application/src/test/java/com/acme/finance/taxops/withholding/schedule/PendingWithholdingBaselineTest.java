package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingWithholdingBaselineTest {
    @Test
    void startsInCreated() {
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("code-877", "title-464");
        assertEquals(PendingWithholdingBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("code-877", "title-464");
        try {
            item.moveTo(PendingWithholdingBaselineStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingWithholdingBaselineStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        PendingWithholdingBaseline item = PendingWithholdingBaselines.newPendingWithholdingBaseline("code-877", "title-464");
        item.setStatus(PendingWithholdingBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingWithholdingBaselineStatus.CREATED), "move");
    }
}
