package com.acme.finance.regreport.filing.filingcheckpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingBaselineTest {
    @Test
    void startsInProposed() {
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-665", "label-474");
        assertEquals(FilingBaselineStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-665", "label-474");
        try {
            item.moveTo(FilingBaselineStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(FilingBaselineStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        FilingBaseline item = FilingBaselines.newFilingBaseline("code-665", "label-474");
        item.setStatus(FilingBaselineStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(FilingBaselineStatus.PROPOSED), "move");
    }
}
