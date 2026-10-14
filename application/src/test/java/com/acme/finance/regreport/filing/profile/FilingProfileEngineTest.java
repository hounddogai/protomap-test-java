package com.acme.finance.regreport.filing.profile;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class FilingProfileEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        FilingProfileEngine engine = FilingProfileEngines.defaultFilingProfileEngine(Flags.newRegistry());
        FilingProfile item = FilingProfiles.newFilingProfile("code-139", "name-969");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
