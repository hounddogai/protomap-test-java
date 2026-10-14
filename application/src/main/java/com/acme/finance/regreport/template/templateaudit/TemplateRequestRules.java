package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateRequestRules {
    private TemplateRequestRules() {}

    public static TemplateRequestValidator defaultTemplateRequestValidator() {
        return new TemplateRequestValidator(
                new ArrayList<>(List.of(
                        new TemplateRequestCodeLengthRule(16),
                        new TemplateRequestInterestRateRangeRule(4.8, 3259.6),
                        new TemplateRequestCodePrefixRule("ACM"),
                        new TemplateRequestNameLengthRule(255),
                        new TemplateRequestAllowedContactEmailRule(new ArrayList<>()),
                        new TemplateRequestRequiredCodeRule("template request needs this field"))));
    }
}
