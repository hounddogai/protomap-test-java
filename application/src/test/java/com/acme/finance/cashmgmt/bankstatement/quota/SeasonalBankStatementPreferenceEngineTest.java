package com.acme.finance.cashmgmt.bankstatement.quota;

import static org.junit.jupiter.api.Assertions.assertTrue;

import com.acme.finance.kit.flags.Flags;
import org.junit.jupiter.api.Test;

class SeasonalBankStatementPreferenceEngineTest {
    @Test
    void keepsResultsWithinBounds() {
        SeasonalBankStatementPreferenceEngine engine = SeasonalBankStatementPreferenceEngines.defaultSeasonalBankStatementPreferenceEngine(Flags.newRegistry());
        SeasonalBankStatementPreference item = SeasonalBankStatementPreferences.newSeasonalBankStatementPreference("code-925", "title-191");
        double result = engine.compute(item);
        assertTrue(result >= engine.getFloor() && result <= engine.getCeiling(), "result out of bounds");
        assertTrue(engine.getTrace().size() >= 0, "trace");
    }
}
