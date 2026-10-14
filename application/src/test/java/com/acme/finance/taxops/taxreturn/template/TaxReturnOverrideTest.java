package com.acme.finance.taxops.taxreturn.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnOverrideTest {
    @Test
    void startsInPlanned() {
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        assertEquals(TaxReturnOverrideStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        try {
            item.moveTo(TaxReturnOverrideStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnOverrideStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        TaxReturnOverride item = TaxReturnOverrides.newTaxReturnOverride("code-228", "title-601");
        item.setStatus(TaxReturnOverrideStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnOverrideStatus.PLANNED), "move");
    }
}
