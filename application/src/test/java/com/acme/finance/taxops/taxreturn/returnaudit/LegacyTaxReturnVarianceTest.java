package com.acme.finance.taxops.taxreturn.returnaudit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class LegacyTaxReturnVarianceTest {
    @Test
    void startsInProposed() {
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("code-51", "name-259");
        assertEquals(LegacyTaxReturnVarianceStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("code-51", "name-259");
        try {
            item.moveTo(LegacyTaxReturnVarianceStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(LegacyTaxReturnVarianceStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        LegacyTaxReturnVariance item = LegacyTaxReturnVariances.newLegacyTaxReturnVariance("code-51", "name-259");
        item.setStatus(LegacyTaxReturnVarianceStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(LegacyTaxReturnVarianceStatus.PROPOSED), "move");
    }
}
