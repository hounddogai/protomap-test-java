package com.acme.finance.investor.fund.mapping;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class DefaultFundMappingTest {
    @Test
    void startsInCreated() {
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("code-461", "name-161");
        assertEquals(DefaultFundMappingStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("code-461", "name-161");
        try {
            item.moveTo(DefaultFundMappingStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(DefaultFundMappingStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        DefaultFundMapping item = DefaultFundMappings.newDefaultFundMapping("code-461", "name-161");
        item.setStatus(DefaultFundMappingStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(DefaultFundMappingStatus.CREATED), "move");
    }
}
