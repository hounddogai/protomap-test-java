package com.acme.finance.regreport.filing.metric;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduledFilingLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduledFilingLedgerEngine engine = ScheduledFilingLedgerEngines.defaultScheduledFilingLedgerEngine(Flags.newRegistry());
        ScheduledFilingLedger item = ScheduledFilingLedgers.newScheduledFilingLedger("code-97", "title-726");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
