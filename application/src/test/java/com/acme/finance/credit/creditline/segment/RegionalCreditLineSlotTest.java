package com.acme.finance.credit.creditline.segment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalCreditLineSlotTest {
    @Test
    void startsInNew() {
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        assertEquals(RegionalCreditLineSlotStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        try {
            item.moveTo(RegionalCreditLineSlotStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalCreditLineSlotStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        RegionalCreditLineSlot item = RegionalCreditLineSlots.newRegionalCreditLineSlot("code-854", "label-748");
        item.setStatus(RegionalCreditLineSlotStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalCreditLineSlotStatus.NEW), "move");
    }
}
