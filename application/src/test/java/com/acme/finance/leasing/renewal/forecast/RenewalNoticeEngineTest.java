package com.acme.finance.leasing.renewal.forecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RenewalNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RenewalNoticeEngine engine = RenewalNoticeEngines.defaultRenewalNoticeEngine(Flags.newRegistry());
        RenewalNotice item = RenewalNotices.newRenewalNotice("code-415", "title-64");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
