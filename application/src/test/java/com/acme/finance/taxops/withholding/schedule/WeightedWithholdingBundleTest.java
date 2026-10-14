package com.acme.finance.taxops.withholding.schedule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedWithholdingBundleTest {
    @Test
    void startsInDraft() {
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("code-640", "name-329");
        assertEquals(WeightedWithholdingBundleStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToClosed() {
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("code-640", "name-329");
        try {
            item.moveTo(WeightedWithholdingBundleStatus.CLOSED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedWithholdingBundleStatus.CLOSED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        WeightedWithholdingBundle item = WeightedWithholdingBundles.newWeightedWithholdingBundle("code-640", "name-329");
        item.setStatus(WeightedWithholdingBundleStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedWithholdingBundleStatus.DRAFT), "move");
    }
}
