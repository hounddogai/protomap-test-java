package com.acme.finance.leasing.renewal.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RenewalTemplateTest {
    @Test
    void startsInRequested() {
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("code-180", "title-843");
        assertEquals(RenewalTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("code-180", "title-843");
        try {
            item.moveTo(RenewalTemplateStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RenewalTemplateStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RenewalTemplate item = RenewalTemplates.newRenewalTemplate("code-180", "title-843");
        item.setStatus(RenewalTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RenewalTemplateStatus.REQUESTED), "move");
    }
}
