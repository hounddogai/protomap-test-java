package com.acme.finance.taxops.taxreturn.adjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTaxReturnAdjustmentTest {
    @Test
    void startsInCreated() {
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        assertEquals(RegionalTaxReturnAdjustmentStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        try {
            item.moveTo(RegionalTaxReturnAdjustmentStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalTaxReturnAdjustmentStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalTaxReturnAdjustment item = RegionalTaxReturnAdjustments.newRegionalTaxReturnAdjustment("code-474", "title-764");
        item.setStatus(RegionalTaxReturnAdjustmentStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalTaxReturnAdjustmentStatus.CREATED), "move");
    }
}
