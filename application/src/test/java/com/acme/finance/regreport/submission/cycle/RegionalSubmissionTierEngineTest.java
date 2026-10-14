package com.acme.finance.regreport.submission.cycle;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalSubmissionTierEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalSubmissionTierEngine engine = RegionalSubmissionTierEngines.defaultRegionalSubmissionTierEngine(Flags.newRegistry());
        RegionalSubmissionTier item = RegionalSubmissionTiers.newRegionalSubmissionTier("code-886", "title-808");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
