package com.acme.finance.regreport.statutoryreturn.returndraft;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class StatutoryReturnManifestTest {
    @Test
    void startsInProposed() {
        StatutoryReturnManifest item = StatutoryReturnManifests.newStatutoryReturnManifest("code-136", "label-504");
        assertEquals(StatutoryReturnManifestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRejected() {
        StatutoryReturnManifest item = StatutoryReturnManifests.newStatutoryReturnManifest("code-136", "label-504");
        try {
            item.moveTo(StatutoryReturnManifestStatus.REJECTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(StatutoryReturnManifestStatus.REJECTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        StatutoryReturnManifest item = StatutoryReturnManifests.newStatutoryReturnManifest("code-136", "label-504");
        item.setStatus(StatutoryReturnManifestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(StatutoryReturnManifestStatus.PROPOSED), "move");
    }
}
