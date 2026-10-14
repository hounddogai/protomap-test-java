package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public final class TemplateSegmentRules {
    private TemplateSegmentRules() {}

    public static TemplateSegmentValidator defaultTemplateSegmentValidator() {
        return new TemplateSegmentValidator(
                new ArrayList<>(List.of(
                        new TemplateSegmentCapacityRangeRule(80, 3600),
                        new TemplateSegmentAllowedCodeRule(new ArrayList<>(List.of("rolling"))),
                        new TemplateSegmentNameLengthRule(64),
                        new TemplateSegmentRequiredReviewerRule("template segment needs this field"),
                        new TemplateSegmentCodeLengthRule(3600))));
    }
}
