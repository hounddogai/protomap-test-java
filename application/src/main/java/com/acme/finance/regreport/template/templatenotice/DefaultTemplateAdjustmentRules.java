package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultTemplateAdjustmentRules {
    private DefaultTemplateAdjustmentRules() {}

    public static DefaultTemplateAdjustmentValidator defaultDefaultTemplateAdjustmentValidator() {
        return new DefaultTemplateAdjustmentValidator(
                new ArrayList<>(List.of(
                        new DefaultTemplateAdjustmentAllowedRegionRule(new ArrayList<>(List.of("capped"))),
                        new DefaultTemplateAdjustmentWindowDaysRangeRule(64, 1000),
                        new DefaultTemplateAdjustmentNameLengthRule(64),
                        new DefaultTemplateAdjustmentRequiredCodeRule("default template adjustment needs this field"),
                        new DefaultTemplateAdjustmentContactEmailLengthRule(3600))));
    }
}
