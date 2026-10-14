package com.acme.finance.revrec.contract.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractProfileTest {
    @Test
    void startsInRequested() {
        ContractProfile item = ContractProfiles.newContractProfile("code-371", "title-735");
        assertEquals(ContractProfileStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        ContractProfile item = ContractProfiles.newContractProfile("code-371", "title-735");
        try {
            item.moveTo(ContractProfileStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractProfileStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        ContractProfile item = ContractProfiles.newContractProfile("code-371", "title-735");
        item.setStatus(ContractProfileStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractProfileStatus.REQUESTED), "move");
    }
}
