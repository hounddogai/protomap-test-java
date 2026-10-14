package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotRuleTest {
    @Test
    void startsInNew() {
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        assertEquals(TaxLotRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToFailed() {
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        try {
            item.moveTo(TaxLotRuleStatus.FAILED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotRuleStatus.FAILED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxLotRule item = TaxLotRules.newTaxLotRule("code-689", "name-34");
        item.setStatus(TaxLotRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotRuleStatus.NEW), "move");
    }
}
