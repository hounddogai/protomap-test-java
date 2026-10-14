package com.acme.finance.investor.nav.template;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryNavTemplateRules {
    private PrimaryNavTemplateRules() {}

    public static PrimaryNavTemplateValidator defaultPrimaryNavTemplateValidator() {
        return new PrimaryNavTemplateValidator(
                new ArrayList<>(List.of(
                        new PrimaryNavTemplateCodeLengthRule(3600),
                        new PrimaryNavTemplateRequiredGlAccountRule("primary nav template needs an entry"),
                        new PrimaryNavTemplateRequiredCodeRule("primary nav template needs this field"))));
    }
}
