package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryTemplateReviewRules {
    private PrimaryTemplateReviewRules() {}

    public static PrimaryTemplateReviewValidator defaultPrimaryTemplateReviewValidator() {
        return new PrimaryTemplateReviewValidator(
                new ArrayList<>(List.of(
                        new PrimaryTemplateReviewGlAccountLengthRule(255),
                        new PrimaryTemplateReviewRatioRangeRule(8.8, 2091.0),
                        new PrimaryTemplateReviewEndsAtRangeRule(80, 120))));
    }
}
