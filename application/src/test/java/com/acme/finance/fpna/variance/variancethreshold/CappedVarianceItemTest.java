package com.acme.finance.fpna.variance.variancethreshold;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedVarianceItemTest {
    @Test
    void startsInCreated() {
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("code-761", "name-310");
        assertEquals(CappedVarianceItemStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("code-761", "name-310");
        try {
            item.moveTo(CappedVarianceItemStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedVarianceItemStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        CappedVarianceItem item = CappedVarianceItems.newCappedVarianceItem("code-761", "name-310");
        item.setStatus(CappedVarianceItemStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedVarianceItemStatus.CREATED), "move");
    }
}
