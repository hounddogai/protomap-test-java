package com.acme.finance.credit.creditline.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineTemplateTest {
    @Test
    void startsInOpen() {
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("code-303", "name-132");
        assertEquals(CreditLineTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("code-303", "name-132");
        try {
            item.moveTo(CreditLineTemplateStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineTemplateStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CreditLineTemplate item = CreditLineTemplates.newCreditLineTemplate("code-303", "name-132");
        item.setStatus(CreditLineTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineTemplateStatus.OPEN), "move");
    }
}
