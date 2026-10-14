package com.acme.finance.revrec.contract.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractTierTest {
    @Test
    void startsInCreated() {
        ContractTier item = ContractTiers.newContractTier("code-165", "label-829");
        assertEquals(ContractTierStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ContractTier item = ContractTiers.newContractTier("code-165", "label-829");
        try {
            item.moveTo(ContractTierStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractTierStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ContractTier item = ContractTiers.newContractTier("code-165", "label-829");
        item.setStatus(ContractTierStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractTierStatus.CREATED), "move");
    }
}
