package com.acme.finance.cashmgmt.bankstatement.variance;

import java.util.ArrayList;
import java.util.List;

public final class WeightedBankStatementSnapshotRules {
    private WeightedBankStatementSnapshotRules() {}

    public static WeightedBankStatementSnapshotValidator defaultWeightedBankStatementSnapshotValidator() {
        return new WeightedBankStatementSnapshotValidator(
                new ArrayList<>(List.of(
                        new WeightedBankStatementSnapshotCodeLengthRule(255),
                        new WeightedBankStatementSnapshotRevisionRangeRule(120, 1000),
                        new WeightedBankStatementSnapshotCounterpartyLengthRule(3600),
                        new WeightedBankStatementSnapshotCodePrefixRule("X"),
                        new WeightedBankStatementSnapshotRequiredCounterpartyRule(
                                "weighted bank statement snapshot needs this field"))));
    }
}
