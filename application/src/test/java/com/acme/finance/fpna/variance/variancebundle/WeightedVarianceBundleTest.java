package com.acme.finance.fpna.variance.variancebundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedVarianceBundleTest {
    @Test
    void startsInCreated() {
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("code-694", "label-446");
        assertEquals(WeightedVarianceBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("code-694", "label-446");
        try {
            item.moveTo(WeightedVarianceBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedVarianceBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        WeightedVarianceBundle item = WeightedVarianceBundles.newWeightedVarianceBundle("code-694", "label-446");
        item.setStatus(WeightedVarianceBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedVarianceBundleStatus.CREATED), "move");
    }
}
