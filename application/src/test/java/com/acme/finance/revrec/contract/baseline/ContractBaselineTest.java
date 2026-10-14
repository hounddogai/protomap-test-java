package com.acme.finance.revrec.contract.baseline;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ContractBaselineTest {
    @Test
    void startsInCreated() {
        ContractBaseline item = ContractBaselines.newContractBaseline("code-910", "title-599");
        assertEquals(ContractBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ContractBaseline item = ContractBaselines.newContractBaseline("code-910", "title-599");
        try {
            item.moveTo(ContractBaselineStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ContractBaselineStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ContractBaseline item = ContractBaselines.newContractBaseline("code-910", "title-599");
        item.setStatus(ContractBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ContractBaselineStatus.CREATED), "move");
    }
}
