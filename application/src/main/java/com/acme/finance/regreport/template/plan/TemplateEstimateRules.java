package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public final class TemplateEstimateRules {
    private TemplateEstimateRules() {}

    public static TemplateEstimateValidator defaultTemplateEstimateValidator() {
        return new TemplateEstimateValidator(
                new ArrayList<>(List.of(
                        new TemplateEstimateApprovedGuardRule(86400),
                        new TemplateEstimateRequiredCodeRule("template estimate needs a value"),
                        new TemplateEstimateTimezoneLengthRule(86400),
                        new TemplateEstimateCodeLengthRule(80),
                        new TemplateEstimateLabelLengthRule(64),
                        new TemplateEstimateRequiredTimezoneRule("template estimate needs an entry"))));
    }
}
