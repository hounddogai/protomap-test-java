package com.acme.finance.cashmgmt.bankstatement.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementSnapshotRules {
    private BankStatementSnapshotRules() {}

    public static BankStatementSnapshotValidator defaultBankStatementSnapshotValidator() {
        return new BankStatementSnapshotValidator(
                new ArrayList<>(List.of(
                        new BankStatementSnapshotCodePrefixRule("REF"),
                        new BankStatementSnapshotPriorityRangeRule(120, 1000),
                        new BankStatementSnapshotTitleLengthRule(16),
                        new BankStatementSnapshotExpiresAtRangeRule(16, 32),
                        new BankStatementSnapshotRequiredCodeRule("bank statement snapshot needs an entry"),
                        new BankStatementSnapshotRequiredEntityCodeRule("bank statement snapshot needs a value"))));
    }
}
