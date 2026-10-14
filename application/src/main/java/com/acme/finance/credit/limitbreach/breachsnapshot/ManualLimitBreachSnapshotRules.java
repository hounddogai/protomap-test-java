package com.acme.finance.credit.limitbreach.breachsnapshot;

import java.util.ArrayList;
import java.util.List;

public final class ManualLimitBreachSnapshotRules {
    private ManualLimitBreachSnapshotRules() {}

    public static ManualLimitBreachSnapshotValidator defaultManualLimitBreachSnapshotValidator() {
        return new ManualLimitBreachSnapshotValidator(
                new ArrayList<>(List.of(
                        new ManualLimitBreachSnapshotRequiredCodeRule("manual limit breach snapshot needs an entry"),
                        new ManualLimitBreachSnapshotCodePrefixRule("Q"),
                        new ManualLimitBreachSnapshotCodeLengthRule(255),
                        new ManualLimitBreachSnapshotActiveGuardRule(1000))));
    }
}
