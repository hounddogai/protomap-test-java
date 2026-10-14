package com.acme.finance.credit.creditline.quota;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualCreditLineGroupTest {
    @Test
    void startsInCreated() {
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("code-656", "name-609");
        assertEquals(ManualCreditLineGroupStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("code-656", "name-609");
        try {
            item.moveTo(ManualCreditLineGroupStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualCreditLineGroupStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualCreditLineGroup item = ManualCreditLineGroups.newManualCreditLineGroup("code-656", "name-609");
        item.setStatus(ManualCreditLineGroupStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualCreditLineGroupStatus.CREATED), "move");
    }
}
