package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateClaimRules {
    private TemplateClaimRules() {}

    public static TemplateClaimValidator defaultTemplateClaimValidator() {
        return new TemplateClaimValidator(
                new ArrayList<>(List.of(
                        new TemplateClaimTitleLengthRule(120),
                        new TemplateClaimRequiredCountryRule("template claim needs an entry"),
                        new TemplateClaimRequiredTitleRule("template claim needs this field"),
                        new TemplateClaimRequiredPhoneRule("template claim needs a value"),
                        new TemplateClaimAllowedTitleRule(new ArrayList<>(List.of("batched", "weighted"))),
                        new TemplateClaimPhoneLengthRule(80))));
    }
}
