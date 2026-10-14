package com.acme.finance.taxops.nexus.bundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveNexusBundleTest {
    @Test
    void startsInCreated() {
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        assertEquals(AdaptiveNexusBundleStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        try {
            item.moveTo(AdaptiveNexusBundleStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveNexusBundleStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AdaptiveNexusBundle item = AdaptiveNexusBundles.newAdaptiveNexusBundle("code-234", "label-738");
        item.setStatus(AdaptiveNexusBundleStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveNexusBundleStatus.CREATED), "move");
    }
}
