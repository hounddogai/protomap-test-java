package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public final class TemplatePreferenceRules {
    private TemplatePreferenceRules() {}

    public static TemplatePreferenceValidator defaultTemplatePreferenceValidator() {
        return new TemplatePreferenceValidator(
                new ArrayList<>(List.of(
                        new TemplatePreferenceSourceLengthRule(16),
                        new TemplatePreferenceRequiredTitleRule("template preference needs a value"),
                        new TemplatePreferenceRequiredSourceRule("template preference needs an entry"),
                        new TemplatePreferenceCodePrefixRule("X"),
                        new TemplatePreferenceRequiredCodeRule("template preference needs a value"),
                        new TemplatePreferenceSummaryLengthRule(86400))));
    }
}
