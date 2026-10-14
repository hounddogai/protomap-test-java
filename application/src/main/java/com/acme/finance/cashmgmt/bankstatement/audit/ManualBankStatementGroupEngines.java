package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public final class ManualBankStatementGroupEngines {
    private ManualBankStatementGroupEngines() {}

    public static ManualBankStatementGroupEngine defaultManualBankStatementGroupEngine() {
        return new ManualBankStatementGroupEngine(
                new ArrayList<>(List.of(
                        new TieredManualBankStatementGroupAdjuster(
                                new ArrayList<>(List.of(7046.0, 7621.0, 8204.0)),
                                new ArrayList<>(List.of(1.16, 0.99, 0.9))),
                        new ManualBankStatementGroupValueDateOffsetAdjuster(1.55),
                        new PercentManualBankStatementGroupAdjuster(-9.7),
                        new MinimumManualBankStatementGroupAdjuster(43.1))),
                new ArrayList<>(),
                0.7,
                93286.9);
    }
}
