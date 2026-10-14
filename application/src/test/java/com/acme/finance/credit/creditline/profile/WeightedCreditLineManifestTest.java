package com.acme.finance.credit.creditline.profile;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedCreditLineManifestTest {
    @Test
    void startsInRequested() {
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("code-583", "title-559");
        assertEquals(WeightedCreditLineManifestStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("code-583", "title-559");
        try {
            item.moveTo(WeightedCreditLineManifestStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedCreditLineManifestStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        WeightedCreditLineManifest item = WeightedCreditLineManifests.newWeightedCreditLineManifest("code-583", "title-559");
        item.setStatus(WeightedCreditLineManifestStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedCreditLineManifestStatus.REQUESTED), "move");
    }
}
