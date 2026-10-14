package com.acme.finance.taxops.withholding.withholdingrule;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingSnapshotRules {
    private WithholdingSnapshotRules() {}

    public static WithholdingSnapshotValidator defaultWithholdingSnapshotValidator() {
        return new WithholdingSnapshotValidator(
                new ArrayList<>(List.of(
                        new WithholdingSnapshotCodeLengthRule(64),
                        new WithholdingSnapshotRequiredReviewerRule("withholding snapshot needs this field"),
                        new WithholdingSnapshotRatioRangeRule(6.7, 3783.1),
                        new WithholdingSnapshotPrincipalRangeRule(6.5, 60.0))));
    }
}
