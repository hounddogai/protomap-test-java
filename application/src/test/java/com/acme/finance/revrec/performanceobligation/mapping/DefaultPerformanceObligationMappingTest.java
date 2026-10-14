package com.acme.finance.revrec.performanceobligation.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultPerformanceObligationMappingTest {
    @Test
    void startsInNew() {
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("code-870", "label-536");
        assertEquals(DefaultPerformanceObligationMappingStatus.NEW, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToRunning() {
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("code-870", "label-536");
        try {
            item.moveTo(DefaultPerformanceObligationMappingStatus.RUNNING);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultPerformanceObligationMappingStatus.RUNNING, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromFailed() {
        DefaultPerformanceObligationMapping item = DefaultPerformanceObligationMappings.newDefaultPerformanceObligationMapping("code-870", "label-536");
        item.setStatus(DefaultPerformanceObligationMappingStatus.FAILED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultPerformanceObligationMappingStatus.NEW), "move");
    }
}
