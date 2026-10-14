package com.acme.finance.credit.creditline.milestone;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CreditLineRuleTest {
    @Test
    void startsInCreated() {
        CreditLineRule item = CreditLineRules.newCreditLineRule("code-43", "name-399");
        assertEquals(CreditLineRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        CreditLineRule item = CreditLineRules.newCreditLineRule("code-43", "name-399");
        try {
            item.moveTo(CreditLineRuleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CreditLineRuleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CreditLineRule item = CreditLineRules.newCreditLineRule("code-43", "name-399");
        item.setStatus(CreditLineRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CreditLineRuleStatus.CREATED), "move");
    }
}
