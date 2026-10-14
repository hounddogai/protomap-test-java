package com.acme.finance.regreport.template.templatemanifest;

import java.util.ArrayList;
import java.util.List;

public final class BatchedTemplateSegmentRules {
    private BatchedTemplateSegmentRules() {}

    public static BatchedTemplateSegmentValidator defaultBatchedTemplateSegmentValidator() {
        return new BatchedTemplateSegmentValidator(
                new ArrayList<>(List.of(
                        new BatchedTemplateSegmentCountryLengthRule(255),
                        new BatchedTemplateSegmentLimitRangeRule(32, 80),
                        new BatchedTemplateSegmentNameLengthRule(16))));
    }
}
