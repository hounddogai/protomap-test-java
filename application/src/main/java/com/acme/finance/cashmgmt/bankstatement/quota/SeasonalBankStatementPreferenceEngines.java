package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalBankStatementPreferenceEngines {
    private SeasonalBankStatementPreferenceEngines() {}

    public static SeasonalBankStatementPreferenceEngine defaultSeasonalBankStatementPreferenceEngine(Registry flags) {
        return new SeasonalBankStatementPreferenceEngine(
                new ArrayList<>(List.of(
                        new FlaggedSeasonalBankStatementPreferenceAdjuster(
                                flags,
                                "seasonal-bank-statement-preference-default",
                                0.2),
                        new CapSeasonalBankStatementPreferenceAdjuster(33491.0),
                        new TieredSeasonalBankStatementPreferenceAdjuster(
                                new ArrayList<>(List.of(7373.0, 7963.0)),
                                new ArrayList<>(List.of(1.16, 0.99))),
                        new MinimumSeasonalBankStatementPreferenceAdjuster(18.5),
                        new RoundingSeasonalBankStatementPreferenceAdjuster(0.25))),
                new ArrayList<>(),
                1.1,
                3997.7);
    }
}
