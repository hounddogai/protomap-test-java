package com.acme.finance.regreport.template.templatemanifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedTemplateSegmentTest {
    @Test
    void startsInProposed() {
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("code-557", "name-512");
        assertEquals(BatchedTemplateSegmentStatus.PROPOSED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToWithdrawn() {
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("code-557", "name-512");
        try {
            item.moveTo(BatchedTemplateSegmentStatus.WITHDRAWN);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedTemplateSegmentStatus.WITHDRAWN, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromWithdrawn() {
        BatchedTemplateSegment item = BatchedTemplateSegments.newBatchedTemplateSegment("code-557", "name-512");
        item.setStatus(BatchedTemplateSegmentStatus.WITHDRAWN);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedTemplateSegmentStatus.PROPOSED), "move");
    }
}
