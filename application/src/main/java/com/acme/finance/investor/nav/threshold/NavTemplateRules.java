package com.acme.finance.investor.nav.threshold;

import java.util.ArrayList;
import java.util.List;

public final class NavTemplateRules {
    private NavTemplateRules() {}

    public static NavTemplateValidator defaultNavTemplateValidator() {
        return new NavTemplateValidator(
                new ArrayList<>(List.of(
                        new NavTemplateCounterpartyLengthRule(16),
                        new NavTemplateRequiredCounterpartyRule("nav template needs this field"),
                        new NavTemplatePinnedGuardRule(3.1),
                        new NavTemplateLimitRangeRule(255, 3600),
                        new NavTemplateAllowedCodeRule(new ArrayList<>(List.of("fallback", "primary"))))));
    }
}
