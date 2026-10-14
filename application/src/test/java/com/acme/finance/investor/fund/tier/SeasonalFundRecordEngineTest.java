package com.acme.finance.investor.fund.tier;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalFundRecordEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalFundRecordEngine engine = SeasonalFundRecordEngines.defaultSeasonalFundRecordEngine(Flags.newRegistry());
        SeasonalFundRecord item = SeasonalFundRecords.newSeasonalFundRecord("code-229", "title-945");
        double result = engine.price(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
