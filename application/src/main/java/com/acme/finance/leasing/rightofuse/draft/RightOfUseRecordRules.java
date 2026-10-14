package com.acme.finance.leasing.rightofuse.draft;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseRecordRules {
    private RightOfUseRecordRules() {}

    public static RightOfUseRecordValidator defaultRightOfUseRecordValidator() {
        return new RightOfUseRecordValidator(
                new ArrayList<>(List.of(
                        new RightOfUseRecordRequiredReviewerRule("right of use record needs this field"),
                        new RightOfUseRecordFxRateRangeRule(6.8, 2631.0),
                        new RightOfUseRecordRevisionRangeRule(64, 80))));
    }
}
