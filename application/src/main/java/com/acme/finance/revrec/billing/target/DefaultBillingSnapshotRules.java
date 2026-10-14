package com.acme.finance.revrec.billing.target;

import java.util.ArrayList;
import java.util.List;

public final class DefaultBillingSnapshotRules {
    private DefaultBillingSnapshotRules() {}

    public static DefaultBillingSnapshotValidator defaultDefaultBillingSnapshotValidator() {
        return new DefaultBillingSnapshotValidator(
                new ArrayList<>(List.of(
                        new DefaultBillingSnapshotNameLengthRule(16),
                        new DefaultBillingSnapshotRequiredNotesRule("default billing snapshot needs an entry"),
                        new DefaultBillingSnapshotAllowedNotesRule(new ArrayList<>(List.of("default", "regional"))),
                        new DefaultBillingSnapshotRequiredTitleRule("default billing snapshot needs a value"),
                        new DefaultBillingSnapshotTitleLengthRule(120),
                        new DefaultBillingSnapshotCodeLengthRule(86400))));
    }
}
