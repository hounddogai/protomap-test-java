package com.acme.finance.revrec.deferral.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedDeferralTemplateTest {
    @Test
    void startsInDraft() {
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        assertEquals(CappedDeferralTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPending() {
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        try {
            item.moveTo(CappedDeferralTemplateStatus.PENDING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedDeferralTemplateStatus.PENDING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        CappedDeferralTemplate item = CappedDeferralTemplates.newCappedDeferralTemplate("code-505", "name-826");
        item.setStatus(CappedDeferralTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedDeferralTemplateStatus.DRAFT), "move");
    }
}
