package com.acme.finance.leasing.renewal.draft;

import java.util.ArrayList;
import java.util.List;

public final class RenewalTemplateRules {
    private RenewalTemplateRules() {}

    public static RenewalTemplateValidator defaultRenewalTemplateValidator() {
        return new RenewalTemplateValidator(
                new ArrayList<>(List.of(
                        new RenewalTemplateRequiredTitleRule("renewal template needs an entry"),
                        new RenewalTemplatePrincipalRangeRule(3.0, 2917.4),
                        new RenewalTemplateTitleLengthRule(64),
                        new RenewalTemplateCodePrefixRule("X"),
                        new RenewalTemplateCodeLengthRule(3600),
                        new RenewalTemplateAllowedCountryRule(new ArrayList<>(List.of("manual"))))));
    }
}
