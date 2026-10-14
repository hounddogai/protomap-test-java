package com.acme.finance.regreport.template.rule;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateBatchTest {
    @Test
    void startsInCreated() {
        TemplateBatch item = TemplateBatches.newTemplateBatch("code-840", "label-678");
        assertEquals(TemplateBatchStatus.CREATED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToValidated() {
        TemplateBatch item = TemplateBatches.newTemplateBatch("code-840", "label-678");
        try {
            item.moveTo(TemplateBatchStatus.VALIDATED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateBatchStatus.VALIDATED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromRetired() {
        TemplateBatch item = TemplateBatches.newTemplateBatch("code-840", "label-678");
        item.setStatus(TemplateBatchStatus.RETIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateBatchStatus.CREATED), "move");
    }
}
