package com.acme.finance.revrec.contract.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractRuleTest {
    @Test
    void startsInDraft() {
        ContractRule item = ContractRules.newContractRule("code-604", "title-33");
        assertEquals(ContractRuleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        ContractRule item = ContractRules.newContractRule("code-604", "title-33");
        try {
            item.moveTo(ContractRuleStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractRuleStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ContractRule item = ContractRules.newContractRule("code-604", "title-33");
        item.setStatus(ContractRuleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractRuleStatus.DRAFT), "move");
    }
}
