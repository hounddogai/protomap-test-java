package com.acme.finance.revrec.standaloneprice.pricewindow;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedStandalonePriceTemplateTest {
    @Test
    void startsInOpen() {
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("code-864", "name-795");
        assertEquals(CappedStandalonePriceTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("code-864", "name-795");
        try {
            item.moveTo(CappedStandalonePriceTemplateStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedStandalonePriceTemplateStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedStandalonePriceTemplate item = CappedStandalonePriceTemplates.newCappedStandalonePriceTemplate("code-864", "name-795");
        item.setStatus(CappedStandalonePriceTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedStandalonePriceTemplateStatus.OPEN), "move");
    }
}
