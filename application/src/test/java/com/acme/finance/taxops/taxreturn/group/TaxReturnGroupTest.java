package com.acme.finance.taxops.taxreturn.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxReturnGroupTest {
    @Test
    void startsInCreated() {
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("code-492", "label-823");
        assertEquals(TaxReturnGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("code-492", "label-823");
        try {
            item.moveTo(TaxReturnGroupStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxReturnGroupStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxReturnGroup item = TaxReturnGroups.newTaxReturnGroup("code-492", "label-823");
        item.setStatus(TaxReturnGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxReturnGroupStatus.CREATED), "move");
    }
}
