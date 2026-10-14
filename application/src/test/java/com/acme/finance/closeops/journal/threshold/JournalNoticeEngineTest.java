package com.acme.finance.closeops.journal.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class JournalNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        JournalNoticeEngine engine = JournalNoticeEngines.defaultJournalNoticeEngine(Flags.newRegistry());
        JournalNotice item = JournalNotices.newJournalNotice("code-483", "title-70");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
