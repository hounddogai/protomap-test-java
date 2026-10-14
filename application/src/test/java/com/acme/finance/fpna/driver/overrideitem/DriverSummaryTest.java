package com.acme.finance.fpna.driver.overrideitem;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DriverSummaryTest {
    @Test
    void startsInProposed() {
        DriverSummary item = DriverSummaries.newDriverSummary("code-51", "name-484");
        assertEquals(DriverSummaryStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToApproved() {
        DriverSummary item = DriverSummaries.newDriverSummary("code-51", "name-484");
        try {
            item.moveTo(DriverSummaryStatus.APPROVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DriverSummaryStatus.APPROVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        DriverSummary item = DriverSummaries.newDriverSummary("code-51", "name-484");
        item.setStatus(DriverSummaryStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(DriverSummaryStatus.PROPOSED), "move");
    }
}
