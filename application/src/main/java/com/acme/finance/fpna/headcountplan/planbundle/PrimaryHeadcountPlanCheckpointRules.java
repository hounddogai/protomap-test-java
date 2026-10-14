package com.acme.finance.fpna.headcountplan.planbundle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryHeadcountPlanCheckpointRules {
    private PrimaryHeadcountPlanCheckpointRules() {}

    public static PrimaryHeadcountPlanCheckpointValidator defaultPrimaryHeadcountPlanCheckpointValidator() {
        return new PrimaryHeadcountPlanCheckpointValidator(
                new ArrayList<>(List.of(
                        new PrimaryHeadcountPlanCheckpointCodeLengthRule(16),
                        new PrimaryHeadcountPlanCheckpointRequiredTitleRule("primary headcount plan checkpoint needs a value"),
                        new PrimaryHeadcountPlanCheckpointCodePrefixRule("ACM"),
                        new PrimaryHeadcountPlanCheckpointRequiredLedgerCodeRule(
                                "primary headcount plan checkpoint needs an entry"),
                        new PrimaryHeadcountPlanCheckpointScoreRangeRule(3.6, 2273.4))));
    }
}
