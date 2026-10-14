package com.acme.finance.fpna.scenario.notice;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioNoticeTest {
    @Test
    void startsInDraft() {
        ScenarioNotice item = ScenarioNotices.newScenarioNotice("code-708", "label-375");
        assertEquals(ScenarioNoticeStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToSuspended() {
        ScenarioNotice item = ScenarioNotices.newScenarioNotice("code-708", "label-375");
        try {
            item.moveTo(ScenarioNoticeStatus.SUSPENDED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioNoticeStatus.SUSPENDED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        ScenarioNotice item = ScenarioNotices.newScenarioNotice("code-708", "label-375");
        item.setStatus(ScenarioNoticeStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioNoticeStatus.DRAFT), "move");
    }
}
