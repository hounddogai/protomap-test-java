package com.acme.finance.revrec.standaloneprice.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StandalonePriceTemplateTest {
    @Test
    void startsInPlanned() {
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("code-324", "label-447");
        assertEquals(StandalonePriceTemplateStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInProgress() {
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("code-324", "label-447");
        try {
            item.moveTo(StandalonePriceTemplateStatus.IN_PROGRESS);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StandalonePriceTemplateStatus.IN_PROGRESS, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        StandalonePriceTemplate item = StandalonePriceTemplates.newStandalonePriceTemplate("code-324", "label-447");
        item.setStatus(StandalonePriceTemplateStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(StandalonePriceTemplateStatus.PLANNED), "move");
    }
}
