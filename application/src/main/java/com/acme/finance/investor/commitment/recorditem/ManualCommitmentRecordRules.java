package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ManualCommitmentRecordRules {
    private ManualCommitmentRecordRules() {}

    public static ManualCommitmentRecordValidator defaultManualCommitmentRecordValidator() {
        return new ManualCommitmentRecordValidator(
                new ArrayList<>(List.of(
                        new ManualCommitmentRecordRequiredLocaleRule("manual commitment record needs a value"),
                        new ManualCommitmentRecordCategoryLengthRule(86400),
                        new ManualCommitmentRecordCostRangeRule(6.4, 3885.8),
                        new ManualCommitmentRecordRequiredCodeRule("manual commitment record needs this field"))));
    }
}
