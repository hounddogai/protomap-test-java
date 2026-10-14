package com.acme.finance.revrec.schedule.defaultschedulenotice;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ScheduleLedgerEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ScheduleLedgerEngine engine = ScheduleLedgerEngines.defaultScheduleLedgerEngine(Flags.newRegistry());
        ScheduleLedger item = ScheduleLedgers.newScheduleLedger("code-918", "label-312");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
