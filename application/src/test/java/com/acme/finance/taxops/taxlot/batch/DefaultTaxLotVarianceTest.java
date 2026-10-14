package com.acme.finance.taxops.taxlot.batch;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultTaxLotVarianceTest {
    @Test
    void startsInCreated() {
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("code-227", "label-515");
        assertEquals(DefaultTaxLotVarianceStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("code-227", "label-515");
        try {
            item.moveTo(DefaultTaxLotVarianceStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultTaxLotVarianceStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultTaxLotVariance item = DefaultTaxLotVariances.newDefaultTaxLotVariance("code-227", "label-515");
        item.setStatus(DefaultTaxLotVarianceStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultTaxLotVarianceStatus.CREATED), "move");
    }
}
