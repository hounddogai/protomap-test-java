package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public final class TemplateThresholdRules {
    private TemplateThresholdRules() {}

    public static TemplateThresholdValidator defaultTemplateThresholdValidator() {
        return new TemplateThresholdValidator(
                new ArrayList<>(List.of(
                        new TemplateThresholdMarginRangeRule(6.3, 231.3),
                        new TemplateThresholdPhoneLengthRule(3600),
                        new TemplateThresholdOwnerIdLengthRule(32),
                        new TemplateThresholdCodePrefixRule("ACM"))));
    }
}
