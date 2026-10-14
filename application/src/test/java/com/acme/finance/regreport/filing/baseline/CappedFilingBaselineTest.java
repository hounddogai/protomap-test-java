package com.acme.finance.regreport.filing.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedFilingBaselineTest {
    @Test
    void startsInPlanned() {
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("code-749", "name-645");
        assertEquals(CappedFilingBaselineStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("code-749", "name-645");
        try {
            item.moveTo(CappedFilingBaselineStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedFilingBaselineStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        CappedFilingBaseline item = CappedFilingBaselines.newCappedFilingBaseline("code-749", "name-645");
        item.setStatus(CappedFilingBaselineStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedFilingBaselineStatus.PLANNED), "move");
    }
}
