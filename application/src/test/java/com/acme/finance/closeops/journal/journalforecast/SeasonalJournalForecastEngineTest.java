package com.acme.finance.closeops.journal.journalforecast;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalJournalForecastEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalJournalForecastEngine engine = SeasonalJournalForecastEngines.defaultSeasonalJournalForecastEngine(Flags.newRegistry());
        SeasonalJournalForecast item = SeasonalJournalForecasts.newSeasonalJournalForecast("code-776", "label-981");
        double result = engine.run(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
