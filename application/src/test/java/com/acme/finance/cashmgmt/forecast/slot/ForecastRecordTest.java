package com.acme.finance.cashmgmt.forecast.slot;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ForecastRecordTest {
    @Test
    void startsInIdle() {
        ForecastRecord item = ForecastRecords.newForecastRecord("code-640", "title-273");
        assertEquals(ForecastRecordStatus.IDLE, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWarming() {
        ForecastRecord item = ForecastRecords.newForecastRecord("code-640", "title-273");
        try {
            item.moveTo(ForecastRecordStatus.WARMING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ForecastRecordStatus.WARMING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromStopped() {
        ForecastRecord item = ForecastRecords.newForecastRecord("code-640", "title-273");
        item.setStatus(ForecastRecordStatus.STOPPED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ForecastRecordStatus.IDLE), "move");
    }
}
