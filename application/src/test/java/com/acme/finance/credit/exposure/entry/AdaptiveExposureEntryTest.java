package com.acme.finance.credit.exposure.entry;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveExposureEntryTest {
    @Test
    void startsInProposed() {
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("code-783", "title-826");
        assertEquals(AdaptiveExposureEntryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("code-783", "title-826");
        try {
            item.moveTo(AdaptiveExposureEntryStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveExposureEntryStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        AdaptiveExposureEntry item = AdaptiveExposureEntries.newAdaptiveExposureEntry("code-783", "title-826");
        item.setStatus(AdaptiveExposureEntryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveExposureEntryStatus.PROPOSED), "move");
    }
}
