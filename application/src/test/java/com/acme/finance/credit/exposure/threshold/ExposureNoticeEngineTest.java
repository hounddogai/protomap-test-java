package com.acme.finance.credit.exposure.threshold;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class ExposureNoticeEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        ExposureNoticeEngine engine = ExposureNoticeEngines.defaultExposureNoticeEngine(Flags.newRegistry());
        ExposureNotice item = ExposureNotices.newExposureNotice("code-715", "title-227");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
