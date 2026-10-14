package com.acme.finance.cashmgmt.cashposition.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CashPositionTemplateTest {
    @Test
    void startsInOpen() {
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        assertEquals(CashPositionTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        try {
            item.moveTo(CashPositionTemplateStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CashPositionTemplateStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CashPositionTemplate item = CashPositionTemplates.newCashPositionTemplate("code-138", "title-330");
        item.setStatus(CashPositionTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CashPositionTemplateStatus.OPEN), "move");
    }
}
