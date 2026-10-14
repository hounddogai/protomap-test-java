package com.acme.finance.cashmgmt.bankstatement.rollup;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementRollupEngines {
    private BankStatementRollupEngines() {}

    public static BankStatementRollupEngine defaultBankStatementRollupEngine() {
        return new BankStatementRollupEngine(
                new ArrayList<>(List.of(
                        new CategoryBankStatementRollupAdjuster(new HashMap<>(Map.of("east", 0.84))),
                        new TieredBankStatementRollupAdjuster(
                                new ArrayList<>(List.of(2576.0, 4311.0)),
                                new ArrayList<>(List.of(1.0, 0.81))),
                        new RoundingBankStatementRollupAdjuster(5.0),
                        new MinimumBankStatementRollupAdjuster(6.8))),
                new ArrayList<>(),
                0.9,
                71626.5);
    }
}
