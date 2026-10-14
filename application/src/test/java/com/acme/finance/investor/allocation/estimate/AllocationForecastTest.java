package com.acme.finance.investor.allocation.estimate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AllocationForecastTest {
    @Test
    void startsInCreated() {
        AllocationForecast item = AllocationForecasts.newAllocationForecast("code-10", "name-238");
        assertEquals(AllocationForecastStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToPublished() {
        AllocationForecast item = AllocationForecasts.newAllocationForecast("code-10", "name-238");
        try {
            item.moveTo(AllocationForecastStatus.PUBLISHED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AllocationForecastStatus.PUBLISHED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        AllocationForecast item = AllocationForecasts.newAllocationForecast("code-10", "name-238");
        item.setStatus(AllocationForecastStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AllocationForecastStatus.CREATED), "move");
    }
}
