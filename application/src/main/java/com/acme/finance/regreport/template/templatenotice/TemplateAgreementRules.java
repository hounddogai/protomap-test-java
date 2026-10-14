package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public final class TemplateAgreementRules {
    private TemplateAgreementRules() {}

    public static TemplateAgreementValidator defaultTemplateAgreementValidator() {
        return new TemplateAgreementValidator(
                new ArrayList<>(List.of(
                        new TemplateAgreementEndsAtRangeRule(255, 1000),
                        new TemplateAgreementLabelLengthRule(80),
                        new TemplateAgreementTagsLimitRule(64, new ArrayList<>(List.of("scheduled", "strict", "global"))),
                        new TemplateAgreementRequiredFiscalPeriodRule("template agreement needs this field"),
                        new TemplateAgreementAllowedCodeRule(new ArrayList<>(List.of("fallback", "batched", "global"))),
                        new TemplateAgreementRequiredCodeRule("template agreement needs a value"))));
    }
}
