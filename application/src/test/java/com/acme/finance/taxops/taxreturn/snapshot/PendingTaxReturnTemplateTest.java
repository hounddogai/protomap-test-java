package com.acme.finance.taxops.taxreturn.snapshot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class PendingTaxReturnTemplateTest {
    @Test
    void startsInNew() {
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("code-52", "title-310");
        assertEquals(PendingTaxReturnTemplateStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("code-52", "title-310");
        try {
            item.moveTo(PendingTaxReturnTemplateStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(PendingTaxReturnTemplateStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        PendingTaxReturnTemplate item = PendingTaxReturnTemplates.newPendingTaxReturnTemplate("code-52", "title-310");
        item.setStatus(PendingTaxReturnTemplateStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(PendingTaxReturnTemplateStatus.NEW), "move");
    }
}
