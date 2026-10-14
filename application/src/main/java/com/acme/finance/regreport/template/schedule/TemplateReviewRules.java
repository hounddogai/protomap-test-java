package com.acme.finance.regreport.template.schedule;

import java.util.ArrayList;
import java.util.List;

public final class TemplateReviewRules {
    private TemplateReviewRules() {}

    public static TemplateReviewValidator defaultTemplateReviewValidator() {
        return new TemplateReviewValidator(
                new ArrayList<>(List.of(
                        new TemplateReviewRequiredFiscalPeriodRule("template review needs this field"),
                        new TemplateReviewExpiresAtRangeRule(255, 86400),
                        new TemplateReviewCodePrefixRule("X"),
                        new TemplateReviewRequiredNameRule("template review needs an entry"),
                        new TemplateReviewSegmentLengthRule(255),
                        new TemplateReviewRequiredCodeRule("template review needs a value"))));
    }
}
