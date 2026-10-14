package com.acme.finance.taxops.taxlot.checkpoint;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotMappingTest {
    @Test
    void startsInOpen() {
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        assertEquals(TaxLotMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        try {
            item.moveTo(TaxLotMappingStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotMappingStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TaxLotMapping item = TaxLotMappings.newTaxLotMapping("code-985", "label-952");
        item.setStatus(TaxLotMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotMappingStatus.OPEN), "move");
    }
}
