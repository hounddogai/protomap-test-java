package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ManualBankStatementRollupEngines {
    private ManualBankStatementRollupEngines() {}

    public static ManualBankStatementRollupEngine defaultManualBankStatementRollupEngine() {
        return new ManualBankStatementRollupEngine(
                new ArrayList<>(List.of(
                        new MinimumManualBankStatementRollupAdjuster(0.4),
                        new ChannelManualBankStatementRollupAdjuster(new HashMap<>(Map.of("retail", 0.82, "east", 1.05))),
                        new ManualBankStatementRollupAmountOffsetAdjuster(0.94),
                        new CapManualBankStatementRollupAdjuster(15724.0),
                        new TieredManualBankStatementRollupAdjuster(
                                new ArrayList<>(List.of(581.0, 807.0, 5459.0, 7583.0)),
                                new ArrayList<>(List.of(0.85, 1.19, 1.19, 1.11))),
                        new RoundingManualBankStatementRollupAdjuster(0.1))),
                new ArrayList<>(),
                2.8,
                93949.8);
    }
}
