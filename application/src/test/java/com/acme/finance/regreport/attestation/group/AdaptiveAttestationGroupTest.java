package com.acme.finance.regreport.attestation.group;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveAttestationGroupTest {
    @Test
    void startsInOpen() {
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        assertEquals(AdaptiveAttestationGroupStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        try {
            item.moveTo(AdaptiveAttestationGroupStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveAttestationGroupStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveAttestationGroup item = AdaptiveAttestationGroups.newAdaptiveAttestationGroup("code-659", "name-801");
        item.setStatus(AdaptiveAttestationGroupStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveAttestationGroupStatus.OPEN), "move");
    }
}
