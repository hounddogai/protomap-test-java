package com.acme.finance.investor.capitalcall.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CapitalCallTemplateTest {
    @Test
    void startsInRequested() {
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("code-911", "label-19");
        assertEquals(CapitalCallTemplateStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("code-911", "label-19");
        try {
            item.moveTo(CapitalCallTemplateStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CapitalCallTemplateStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        CapitalCallTemplate item = CapitalCallTemplates.newCapitalCallTemplate("code-911", "label-19");
        item.setStatus(CapitalCallTemplateStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CapitalCallTemplateStatus.REQUESTED), "move");
    }
}
