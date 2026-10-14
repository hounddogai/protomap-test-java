package com.acme.finance.taxops.taxreturn.review;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnMappingTest {
    @Test
    void startsInProposed() {
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        assertEquals(TaxReturnMappingStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        try {
            item.moveTo(TaxReturnMappingStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnMappingStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        TaxReturnMapping item = TaxReturnMappings.newTaxReturnMapping("code-255", "label-834");
        item.setStatus(TaxReturnMappingStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnMappingStatus.PROPOSED), "move");
    }
}
