package com.acme.finance.fpna.variance.target;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TieredVariancePolicyTest {
    @Test
    void startsInOpen() {
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("code-486", "label-517");
        assertEquals(TieredVariancePolicyStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("code-486", "label-517");
        try {
            item.moveTo(TieredVariancePolicyStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TieredVariancePolicyStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        TieredVariancePolicy item = TieredVariancePolicies.newTieredVariancePolicy("code-486", "label-517");
        item.setStatus(TieredVariancePolicyStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TieredVariancePolicyStatus.OPEN), "move");
    }
}
