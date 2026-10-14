package com.acme.finance.leasing.rightofuse.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RightOfUseBaselineTest {
    @Test
    void startsInCreated() {
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("code-832", "name-854");
        assertEquals(RightOfUseBaselineStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("code-832", "name-854");
        try {
            item.moveTo(RightOfUseBaselineStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RightOfUseBaselineStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        RightOfUseBaseline item = RightOfUseBaselines.newRightOfUseBaseline("code-832", "name-854");
        item.setStatus(RightOfUseBaselineStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RightOfUseBaselineStatus.CREATED), "move");
    }
}
