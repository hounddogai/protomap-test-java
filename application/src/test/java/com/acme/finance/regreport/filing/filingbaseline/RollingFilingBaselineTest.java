package com.acme.finance.regreport.filing.filingbaseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingFilingBaselineTest {
    @Test
    void startsInDraft() {
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("code-72", "label-834");
        assertEquals(RollingFilingBaselineStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("code-72", "label-834");
        try {
            item.moveTo(RollingFilingBaselineStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingFilingBaselineStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        RollingFilingBaseline item = RollingFilingBaselines.newRollingFilingBaseline("code-72", "label-834");
        item.setStatus(RollingFilingBaselineStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingFilingBaselineStatus.DRAFT), "move");
    }
}
