package com.acme.finance.regreport.template.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class RegionalTemplateTierTest {
    @Test
    void startsInOpen() {
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("code-965", "name-592");
        assertEquals(RegionalTemplateTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToReopened() {
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("code-965", "name-592");
        try {
            item.moveTo(RegionalTemplateTierStatus.REOPENED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(RegionalTemplateTierStatus.REOPENED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        RegionalTemplateTier item = RegionalTemplateTiers.newRegionalTemplateTier("code-965", "name-592");
        item.setStatus(RegionalTemplateTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(RegionalTemplateTierStatus.OPEN), "move");
    }
}
