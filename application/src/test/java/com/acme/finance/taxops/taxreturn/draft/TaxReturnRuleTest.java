package com.acme.finance.taxops.taxreturn.draft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnRuleTest {
    @Test
    void startsInNew() {
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("code-341", "label-61");
        assertEquals(TaxReturnRuleStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToDone() {
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("code-341", "label-61");
        try {
            item.moveTo(TaxReturnRuleStatus.DONE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnRuleStatus.DONE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        TaxReturnRule item = TaxReturnRules.newTaxReturnRule("code-341", "label-61");
        item.setStatus(TaxReturnRuleStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnRuleStatus.NEW), "move");
    }
}
