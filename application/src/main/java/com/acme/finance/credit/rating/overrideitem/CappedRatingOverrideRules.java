package com.acme.finance.credit.rating.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class CappedRatingOverrideRules {
    private CappedRatingOverrideRules() {}

    public static CappedRatingOverrideValidator defaultCappedRatingOverrideValidator() {
        return new CappedRatingOverrideValidator(
                new ArrayList<>(List.of(
                        new CappedRatingOverrideLabelLengthRule(255),
                        new CappedRatingOverrideRequiredLabelRule("capped rating override needs this field"),
                        new CappedRatingOverrideWeightRangeRule(2.8, 1209.4))));
    }
}
