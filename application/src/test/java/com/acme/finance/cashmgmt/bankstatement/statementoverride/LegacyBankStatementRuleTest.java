package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyBankStatementRuleTest {
    @Test
    void startsInCreated() {
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        assertEquals(LegacyBankStatementRuleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        try {
            item.moveTo(LegacyBankStatementRuleStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyBankStatementRuleStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        LegacyBankStatementRule item = LegacyBankStatementRules.newLegacyBankStatementRule("code-379", "label-436");
        item.setStatus(LegacyBankStatementRuleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyBankStatementRuleStatus.CREATED), "move");
    }
}
