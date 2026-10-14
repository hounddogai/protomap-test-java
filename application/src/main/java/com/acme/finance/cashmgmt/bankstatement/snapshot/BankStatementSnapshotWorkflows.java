package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.clock.Clock;
import java.util.ArrayList;

public final class BankStatementSnapshotWorkflows {
    private BankStatementSnapshotWorkflows() {}

    public static BankStatementSnapshotWorkflow newBankStatementSnapshotWorkflow(BankStatementSnapshotStore store, Clock clock) {
        return new BankStatementSnapshotWorkflow(
                store,
                BankStatementSnapshotRules.defaultBankStatementSnapshotValidator(),
                clock,
                new ArrayList<>(),
                BankStatementSnapshotEngines.defaultBankStatementSnapshotEngine());
    }
}
