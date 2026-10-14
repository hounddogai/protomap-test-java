package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementSnapshotEngines {
    private BankStatementSnapshotEngines() {}

    public static BankStatementSnapshotEngine defaultBankStatementSnapshotEngine() {
        return new BankStatementSnapshotEngine(
                new ArrayList<>(List.of(
                        new RoundingBankStatementSnapshotAdjuster(0.5),
                        new PercentBankStatementSnapshotAdjuster(16.4),
                        new MinimumBankStatementSnapshotAdjuster(12.5))),
                new ArrayList<>(),
                4.1,
                31858.8);
    }
}
