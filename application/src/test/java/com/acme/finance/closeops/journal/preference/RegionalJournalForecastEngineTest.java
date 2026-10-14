package com.acme.finance.closeops.journal.preference;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class RegionalJournalForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        RegionalJournalForecastEngine engine = RegionalJournalForecastEngines.defaultRegionalJournalForecastEngine(Flags.newRegistry());
        RegionalJournalForecast item = RegionalJournalForecasts.newRegionalJournalForecast("code-325", "title-855");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
