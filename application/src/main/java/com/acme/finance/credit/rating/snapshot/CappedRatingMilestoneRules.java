package com.acme.finance.credit.rating.snapshot;

import java.util.ArrayList;
import java.util.List;

public final class CappedRatingMilestoneRules {
    private CappedRatingMilestoneRules() {}

    public static CappedRatingMilestoneValidator defaultCappedRatingMilestoneValidator() {
        return new CappedRatingMilestoneValidator(
                new ArrayList<>(List.of(
                        new CappedRatingMilestoneApprovalLimitRangeRule(8.4, 4256.1),
                        new CappedRatingMilestoneRequiredCodeRule("capped rating milestone needs an entry"),
                        new CappedRatingMilestonePhoneLengthRule(1000),
                        new CappedRatingMilestoneAllowedCodeRule(new ArrayList<>()),
                        new CappedRatingMilestoneCodeLengthRule(86400))));
    }
}
