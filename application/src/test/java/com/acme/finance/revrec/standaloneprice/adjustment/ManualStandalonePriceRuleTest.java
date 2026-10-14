package com.acme.finance.revrec.standaloneprice.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualStandalonePriceRuleTest {
    @Test
    void startsInPlanned() {
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("code-423", "title-194");
        assertEquals(ManualStandalonePriceRuleStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("code-423", "title-194");
        try {
            item.moveTo(ManualStandalonePriceRuleStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualStandalonePriceRuleStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ManualStandalonePriceRule item = ManualStandalonePriceRules.newManualStandalonePriceRule("code-423", "title-194");
        item.setStatus(ManualStandalonePriceRuleStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualStandalonePriceRuleStatus.PLANNED), "move");
    }
}
