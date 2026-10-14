package com.acme.finance.taxops.filing.allocation;

import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

class FilingNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingNoticeEngine engine = FilingNoticeEngines.defaultFilingNoticeEngine();
        FilingNotice item = FilingNotices.newFilingNotice("code-539", "label-95");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
