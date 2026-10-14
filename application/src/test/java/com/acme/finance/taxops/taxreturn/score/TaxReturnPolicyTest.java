package com.acme.finance.taxops.taxreturn.score;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnPolicyTest {
    @Test
    void startsInPlanned() {
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("code-92", "title-41");
        assertEquals(TaxReturnPolicyStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToCompleted() {
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("code-92", "title-41");
        try {
            item.moveTo(TaxReturnPolicyStatus.COMPLETED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnPolicyStatus.COMPLETED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnPolicy item = TaxReturnPolicies.newTaxReturnPolicy("code-92", "title-41");
        item.setStatus(TaxReturnPolicyStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnPolicyStatus.PLANNED), "move");
    }
}
