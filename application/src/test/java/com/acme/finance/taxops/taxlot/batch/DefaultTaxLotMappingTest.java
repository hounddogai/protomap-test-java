package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotMappingTest {
    @Test
    void startsInCreated() {
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        assertEquals(DefaultTaxLotMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRetired() {
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        try {
            item.moveTo(DefaultTaxLotMappingStatus.RETIRED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxLotMappingStatus.RETIRED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultTaxLotMapping item = DefaultTaxLotMappings.newDefaultTaxLotMapping("code-953", "name-568");
        item.setStatus(DefaultTaxLotMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxLotMappingStatus.CREATED), "move");
    }
}
