package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFilingSnapshotRules {
    private GlobalFilingSnapshotRules() {}

    public static GlobalFilingSnapshotValidator defaultGlobalFilingSnapshotValidator() {
        return new GlobalFilingSnapshotValidator(
                new ArrayList<>(List.of(
                        new GlobalFilingSnapshotCreatedAtRangeRule(3600, 86400),
                        new GlobalFilingSnapshotTitleLengthRule(80),
                        new GlobalFilingSnapshotRequiredTitleRule("global filing snapshot needs this field"),
                        new GlobalFilingSnapshotRequiredPhoneRule("global filing snapshot needs this field"),
                        new GlobalFilingSnapshotAllowedPhoneRule(new ArrayList<>(List.of("manual", "fallback"))))));
    }
}
