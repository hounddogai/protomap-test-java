package com.acme.finance.taxops.taxlot.variance;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TaxLotVarianceTest {
    @Test
    void startsInCreated() {
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("code-816", "label-104");
        assertEquals(TaxLotVarianceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("code-816", "label-104");
        try {
            item.moveTo(TaxLotVarianceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TaxLotVarianceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TaxLotVariance item = TaxLotVariances.newTaxLotVariance("code-816", "label-104");
        item.setStatus(TaxLotVarianceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TaxLotVarianceStatus.CREATED), "move");
    }
}
