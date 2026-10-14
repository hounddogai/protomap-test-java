package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public final class TemplateDigestRules {
    private TemplateDigestRules() {}

    public static TemplateDigestValidator defaultTemplateDigestValidator() {
        return new TemplateDigestValidator(
                new ArrayList<>(List.of(
                        new TemplateDigestCodePrefixRule("Q"),
                        new TemplateDigestRequiredNameRule("template digest needs an entry"),
                        new TemplateDigestCodeLengthRule(120))));
    }
}
