package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanCheckpointRules {
    private HeadcountPlanCheckpointRules() {}

    public static HeadcountPlanCheckpointValidator defaultHeadcountPlanCheckpointValidator() {
        return new HeadcountPlanCheckpointValidator(
                new ArrayList<>(List.of(
                        new HeadcountPlanCheckpointRequiredCodeRule("headcount plan checkpoint needs an entry"),
                        new HeadcountPlanCheckpointLocaleLengthRule(1000),
                        new HeadcountPlanCheckpointInterestRateRangeRule(0.4, 4743.6))));
    }
}
