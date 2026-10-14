package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementScoreEngines {
    private BankStatementScoreEngines() {}

    public static BankStatementScoreEngine defaultBankStatementScoreEngine(Registry flags) {
        return new BankStatementScoreEngine(
                new ArrayList<>(List.of(
                        new CapBankStatementScoreAdjuster(47046.0),
                        new RoundingBankStatementScoreAdjuster(1.0),
                        new PercentBankStatementScoreAdjuster(16.1),
                        new FlaggedBankStatementScoreAdjuster(flags, "bank-statement-score-global", 7.8),
                        new BankStatementScoreCostOffsetAdjuster(0.89),
                        new TieredBankStatementScoreAdjuster(
                                new ArrayList<>(List.of(1714.0, 3664.0, 4735.0, 9024.0)),
                                new ArrayList<>(List.of(0.96, 1.06, 1.06, 0.93))))),
                new ArrayList<>(),
                0.5,
                79266.9);
    }
}
