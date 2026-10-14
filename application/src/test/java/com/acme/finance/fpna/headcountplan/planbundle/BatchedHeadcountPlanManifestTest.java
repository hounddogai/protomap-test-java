package com.acme.finance.fpna.headcountplan.planbundle;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class BatchedHeadcountPlanManifestTest {
    @Test
    void startsInDraft() {
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        assertEquals(BatchedHeadcountPlanManifestStatus.DRAFT, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToActive() {
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        try {
            item.moveTo(BatchedHeadcountPlanManifestStatus.ACTIVE);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(BatchedHeadcountPlanManifestStatus.ACTIVE, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromClosed() {
        BatchedHeadcountPlanManifest item = BatchedHeadcountPlanManifests.newBatchedHeadcountPlanManifest("code-363", "label-627");
        item.setStatus(BatchedHeadcountPlanManifestStatus.CLOSED);
        assertThrows(RuntimeException.class, () -> item.moveTo(BatchedHeadcountPlanManifestStatus.DRAFT), "move");
    }
}
