package com.acme.finance.investor.fund.preference;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ManualFundMappingTest {
    @Test
    void startsInCreated() {
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("code-517", "label-298");
        assertEquals(ManualFundMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("code-517", "label-298");
        try {
            item.moveTo(ManualFundMappingStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ManualFundMappingStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        ManualFundMapping item = ManualFundMappings.newManualFundMapping("code-517", "label-298");
        item.setStatus(ManualFundMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ManualFundMappingStatus.CREATED), "move");
    }
}
