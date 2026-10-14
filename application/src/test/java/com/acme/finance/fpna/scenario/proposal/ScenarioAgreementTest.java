package com.acme.finance.fpna.scenario.proposal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ScenarioAgreementTest {
    @Test
    void startsInPlanned() {
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("code-318", "label-253");
        assertEquals(ScenarioAgreementStatus.PLANNED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToScheduled() {
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("code-318", "label-253");
        try {
            item.moveTo(ScenarioAgreementStatus.SCHEDULED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ScenarioAgreementStatus.SCHEDULED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromCancelled() {
        ScenarioAgreement item = ScenarioAgreements.newScenarioAgreement("code-318", "label-253");
        item.setStatus(ScenarioAgreementStatus.CANCELLED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ScenarioAgreementStatus.PLANNED), "move");
    }
}
