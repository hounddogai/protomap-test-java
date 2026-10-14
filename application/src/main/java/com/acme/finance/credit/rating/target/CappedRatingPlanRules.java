package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public final class CappedRatingPlanRules {
    private CappedRatingPlanRules() {}

    public static CappedRatingPlanValidator defaultCappedRatingPlanValidator() {
        return new CappedRatingPlanValidator(
                new ArrayList<>(List.of(
                        new CappedRatingPlanContactEmailLengthRule(1000),
                        new CappedRatingPlanApprovalLimitRangeRule(2.2, 4673.9),
                        new CappedRatingPlanQuantityRangeRule(1000, 3600),
                        new CappedRatingPlanCodePrefixRule("ACM"),
                        new CappedRatingPlanLabelLengthRule(32))));
    }
}
