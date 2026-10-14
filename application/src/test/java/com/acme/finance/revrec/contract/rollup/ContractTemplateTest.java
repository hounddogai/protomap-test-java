package com.acme.finance.revrec.contract.rollup;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractTemplateTest {
    @Test
    void startsInOpen() {
        ContractTemplate item = ContractTemplates.newContractTemplate("code-71", "label-10");
        assertEquals(ContractTemplateStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        ContractTemplate item = ContractTemplates.newContractTemplate("code-71", "label-10");
        try {
            item.moveTo(ContractTemplateStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractTemplateStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ContractTemplate item = ContractTemplates.newContractTemplate("code-71", "label-10");
        item.setStatus(ContractTemplateStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractTemplateStatus.OPEN), "move");
    }
}
