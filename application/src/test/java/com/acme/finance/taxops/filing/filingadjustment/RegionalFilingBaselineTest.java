package com.acme.finance.taxops.filing.filingadjustment;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalFilingBaselineTest {
    @Test
    void startsInCreated() {
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("code-838", "name-910");
        assertEquals(RegionalFilingBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("code-838", "name-910");
        try {
            item.moveTo(RegionalFilingBaselineStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalFilingBaselineStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RegionalFilingBaseline item = RegionalFilingBaselines.newRegionalFilingBaseline("code-838", "name-910");
        item.setStatus(RegionalFilingBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalFilingBaselineStatus.CREATED), "move");
    }
}
