package com.acme.finance.investor.capitalcall.template;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class GlobalCapitalCallMappingTest {
    @Test
    void startsInOpen() {
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("code-723", "title-897");
        assertEquals(GlobalCapitalCallMappingStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("code-723", "title-897");
        try {
            item.moveTo(GlobalCapitalCallMappingStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(GlobalCapitalCallMappingStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        GlobalCapitalCallMapping item = GlobalCapitalCallMappings.newGlobalCapitalCallMapping("code-723", "title-897");
        item.setStatus(GlobalCapitalCallMappingStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(GlobalCapitalCallMappingStatus.OPEN), "move");
    }
}
