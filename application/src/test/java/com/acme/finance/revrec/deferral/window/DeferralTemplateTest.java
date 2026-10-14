package com.acme.finance.revrec.deferral.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DeferralTemplateTest {
    @Test
    void startsInOpen() {
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("code-32", "name-284");
        assertEquals(DeferralTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("code-32", "name-284");
        try {
            item.moveTo(DeferralTemplateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DeferralTemplateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        DeferralTemplate item = DeferralTemplates.newDeferralTemplate("code-32", "name-284");
        item.setStatus(DeferralTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DeferralTemplateStatus.OPEN), "move");
    }
}
