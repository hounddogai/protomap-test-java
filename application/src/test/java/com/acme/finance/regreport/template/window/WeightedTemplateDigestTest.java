package com.acme.finance.regreport.template.window;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class WeightedTemplateDigestTest {
    @Test
    void startsInOpen() {
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("code-549", "title-56");
        assertEquals(WeightedTemplateDigestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToResolved() {
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("code-549", "title-56");
        try {
            item.moveTo(WeightedTemplateDigestStatus.RESOLVED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(WeightedTemplateDigestStatus.RESOLVED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        WeightedTemplateDigest item = WeightedTemplateDigests.newWeightedTemplateDigest("code-549", "title-56");
        item.setStatus(WeightedTemplateDigestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(WeightedTemplateDigestStatus.OPEN), "move");
    }
}
