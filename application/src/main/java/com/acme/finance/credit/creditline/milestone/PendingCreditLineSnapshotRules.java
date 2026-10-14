package com.acme.finance.credit.creditline.milestone;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineSnapshotRules {
    private PendingCreditLineSnapshotRules() {}

    public static PendingCreditLineSnapshotValidator defaultPendingCreditLineSnapshotValidator() {
        return new PendingCreditLineSnapshotValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineSnapshotCodeLengthRule(3600),
                        new PendingCreditLineSnapshotNameLengthRule(16),
                        new PendingCreditLineSnapshotRequiredFiscalPeriodRule("pending credit line snapshot needs a value"),
                        new PendingCreditLineSnapshotRequiredCodeRule("pending credit line snapshot needs a value"))));
    }
}
