package com.acme.finance.taxops.withholding.withholdingbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class CappedWithholdingBundleTest {
    @Test
    void startsInOpen() {
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("code-911", "label-299");
        assertEquals(CappedWithholdingBundleStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToArchived() {
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("code-911", "label-299");
        try {
            item.moveTo(CappedWithholdingBundleStatus.ARCHIVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(CappedWithholdingBundleStatus.ARCHIVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        CappedWithholdingBundle item = CappedWithholdingBundles.newCappedWithholdingBundle("code-911", "label-299");
        item.setStatus(CappedWithholdingBundleStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(CappedWithholdingBundleStatus.OPEN), "move");
    }
}
