package com.acme.finance.cashmgmt.sweep.profile;

import java.util.ArrayList;
import java.util.List;

public final class SweepGroupRules {
    private SweepGroupRules() {}

    public static SweepGroupValidator defaultSweepGroupValidator() {
        return new SweepGroupValidator(
                new ArrayList<>(List.of(
                        new SweepGroupRequiredLedgerCodeRule("sweep group needs this field"),
                        new SweepGroupRequiredTitleRule("sweep group needs an entry"),
                        new SweepGroupMarginRangeRule(3.9, 403.1),
                        new SweepGroupLedgerCodeLengthRule(16),
                        new SweepGroupSegmentLengthRule(32),
                        new SweepGroupCodePrefixRule("OPS"))));
    }
}
