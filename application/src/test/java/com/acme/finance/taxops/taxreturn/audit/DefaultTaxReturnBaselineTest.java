package com.acme.finance.taxops.taxreturn.audit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxReturnBaselineTest {
    @Test
    void startsInCreated() {
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("code-317", "label-449");
        assertEquals(DefaultTaxReturnBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("code-317", "label-449");
        try {
            item.moveTo(DefaultTaxReturnBaselineStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxReturnBaselineStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultTaxReturnBaseline item = DefaultTaxReturnBaselines.newDefaultTaxReturnBaseline("code-317", "label-449");
        item.setStatus(DefaultTaxReturnBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxReturnBaselineStatus.CREATED), "move");
    }
}
