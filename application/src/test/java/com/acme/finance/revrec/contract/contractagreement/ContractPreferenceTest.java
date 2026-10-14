package com.acme.finance.revrec.contract.contractagreement;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractPreferenceTest {
    @Test
    void startsInCreated() {
        ContractPreference item = ContractPreferences.newContractPreference("code-916", "title-780");
        assertEquals(ContractPreferenceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        ContractPreference item = ContractPreferences.newContractPreference("code-916", "title-780");
        try {
            item.moveTo(ContractPreferenceStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractPreferenceStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ContractPreference item = ContractPreferences.newContractPreference("code-916", "title-780");
        item.setStatus(ContractPreferenceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractPreferenceStatus.CREATED), "move");
    }
}
