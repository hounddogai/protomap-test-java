package com.acme.finance.taxops.filing.segment;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingProfileEngine engine = FilingProfileEngines.defaultFilingProfileEngine(Flags.newRegistry());
        FilingProfile item = FilingProfiles.newFilingProfile("code-977", "title-514");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
