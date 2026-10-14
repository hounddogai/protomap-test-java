package com.acme.finance.investor.nav.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class FallbackNavTemplateRules {
    private FallbackNavTemplateRules() {}

    public static FallbackNavTemplateValidator defaultFallbackNavTemplateValidator() {
        return new FallbackNavTemplateValidator(
                new ArrayList<>(List.of(
                        new FallbackNavTemplateTitleLengthRule(3600),
                        new FallbackNavTemplateRequiredEntityCodeRule("fallback nav template needs an entry"),
                        new FallbackNavTemplateCurrencyLengthRule(16),
                        new FallbackNavTemplateSequenceRangeRule(120, 86400))));
    }
}
