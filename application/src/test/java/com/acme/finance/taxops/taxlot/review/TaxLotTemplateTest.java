package com.acme.finance.taxops.taxlot.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotTemplateTest {
    @Test
    void startsInDraft() {
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        assertEquals(TaxLotTemplateStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        try {
            item.moveTo(TaxLotTemplateStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotTemplateStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        TaxLotTemplate item = TaxLotTemplates.newTaxLotTemplate("code-927", "name-453");
        item.setStatus(TaxLotTemplateStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotTemplateStatus.DRAFT), "move");
    }
}
