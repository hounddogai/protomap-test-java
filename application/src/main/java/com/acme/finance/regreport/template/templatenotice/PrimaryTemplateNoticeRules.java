package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryTemplateNoticeRules {
    private PrimaryTemplateNoticeRules() {}

    public static PrimaryTemplateNoticeValidator defaultPrimaryTemplateNoticeValidator() {
        return new PrimaryTemplateNoticeValidator(
                new ArrayList<>(List.of(
                        new PrimaryTemplateNoticeRequiredCodeRule("primary template notice needs an entry"),
                        new PrimaryTemplateNoticeRequiredCountryRule("primary template notice needs a value"),
                        new PrimaryTemplateNoticeCodeLengthRule(16))));
    }
}
