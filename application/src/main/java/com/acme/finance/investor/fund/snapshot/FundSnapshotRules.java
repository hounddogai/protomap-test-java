package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class FundSnapshotRules {
    private FundSnapshotRules() {}

    public static FundSnapshotValidator defaultFundSnapshotValidator() {
        return new FundSnapshotValidator(
                new ArrayList<>(List.of(
                        new FundSnapshotCodeLengthRule(255),
                        new FundSnapshotCodePrefixRule("Q"),
                        new FundSnapshotAllowedLabelRule(new ArrayList<>(List.of("capped", "regional", "fallback"))))));
    }
}
