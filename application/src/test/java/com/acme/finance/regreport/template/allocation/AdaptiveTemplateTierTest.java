package com.acme.finance.regreport.template.allocation;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class AdaptiveTemplateTierTest {
    @Test
    void startsInOpen() {
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("code-937", "title-606");
        assertEquals(AdaptiveTemplateTierStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("code-937", "title-606");
        try {
            item.moveTo(AdaptiveTemplateTierStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(AdaptiveTemplateTierStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        AdaptiveTemplateTier item = AdaptiveTemplateTiers.newAdaptiveTemplateTier("code-937", "title-606");
        item.setStatus(AdaptiveTemplateTierStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(AdaptiveTemplateTierStatus.OPEN), "move");
    }
}
