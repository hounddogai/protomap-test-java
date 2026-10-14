package com.acme.finance.regreport.validation.manifest;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class ValidationManifestTest {
    @Test
    void startsInOpen() {
        ValidationManifest item = ValidationManifests.newValidationManifest("code-126", "name-43");
        assertEquals(ValidationManifestStatus.OPEN, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToInReview() {
        ValidationManifest item = ValidationManifests.newValidationManifest("code-126", "name-43");
        try {
            item.moveTo(ValidationManifestStatus.IN_REVIEW);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(ValidationManifestStatus.IN_REVIEW, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromArchived() {
        ValidationManifest item = ValidationManifests.newValidationManifest("code-126", "name-43");
        item.setStatus(ValidationManifestStatus.ARCHIVED);
        assertThrows(RuntimeException.class, () -> item.moveTo(ValidationManifestStatus.OPEN), "move");
    }
}
