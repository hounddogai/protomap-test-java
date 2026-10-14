package com.acme.finance.fpna.scenario.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RollingScenarioNoticeTest {
    @Test
    void startsInRequested() {
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        assertEquals(RollingScenarioNoticeStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRevoked() {
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        try {
            item.moveTo(RollingScenarioNoticeStatus.REVOKED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RollingScenarioNoticeStatus.REVOKED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        RollingScenarioNotice item = RollingScenarioNotices.newRollingScenarioNotice("code-782", "name-778");
        item.setStatus(RollingScenarioNoticeStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RollingScenarioNoticeStatus.REQUESTED), "move");
    }
}
