package com.acme.finance.taxops.nexus.budget;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalNexusDigestTest {
    @Test
    void startsInProposed() {
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("code-822", "title-890");
        assertEquals(GlobalNexusDigestStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("code-822", "title-890");
        try {
            item.moveTo(GlobalNexusDigestStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalNexusDigestStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        GlobalNexusDigest item = GlobalNexusDigests.newGlobalNexusDigest("code-822", "title-890");
        item.setStatus(GlobalNexusDigestStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalNexusDigestStatus.PROPOSED), "move");
    }
}
