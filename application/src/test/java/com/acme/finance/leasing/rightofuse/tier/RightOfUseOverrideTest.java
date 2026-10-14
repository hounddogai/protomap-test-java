package com.acme.finance.leasing.rightofuse.tier;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseOverrideTest {
    @Test
    void startsInCreated() {
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("code-444", "label-223");
        assertEquals(RightOfUseOverrideStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("code-444", "label-223");
        try {
            item.moveTo(RightOfUseOverrideStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseOverrideStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseOverride item = RightOfUseOverrides.newRightOfUseOverride("code-444", "label-223");
        item.setStatus(RightOfUseOverrideStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseOverrideStatus.CREATED), "move");
    }
}
