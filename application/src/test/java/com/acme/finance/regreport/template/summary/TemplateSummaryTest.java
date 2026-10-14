package com.acme.finance.regreport.template.summary;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class TemplateSummaryTest {
    @Test
    void startsInRequested() {
        TemplateSummary item = TemplateSummaries.newTemplateSummary("code-317", "label-6");
        assertEquals(TemplateSummaryStatus.REQUESTED, item.getStatus(), "status");
        assertTrue(!item.isTerminal(), "terminal");
    }

    @Test
    void movesToGranted() {
        TemplateSummary item = TemplateSummaries.newTemplateSummary("code-317", "label-6");
        try {
            item.moveTo(TemplateSummaryStatus.GRANTED);
        } catch (RuntimeException failure) {
            throw new AssertionError("unexpected empty result");
        }
        assertEquals(TemplateSummaryStatus.GRANTED, item.getStatus(), "status");
    }

    @Test
    void rejectsMovesFromExpired() {
        TemplateSummary item = TemplateSummaries.newTemplateSummary("code-317", "label-6");
        item.setStatus(TemplateSummaryStatus.EXPIRED);
        assertThrows(RuntimeException.class, () -> item.moveTo(TemplateSummaryStatus.REQUESTED), "move");
    }
}
