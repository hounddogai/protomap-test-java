package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTemplateRecordRules {
    private FallbackTemplateRecordRules() {}

    public static FallbackTemplateRecordValidator defaultFallbackTemplateRecordValidator() {
        return new FallbackTemplateRecordValidator(
                new ArrayList<>(List.of(
                        new FallbackTemplateRecordAllowedCategoryRule(new ArrayList<>(List.of("fallback", "capped", "primary"))),
                        new FallbackTemplateRecordRequiredCodeRule("fallback template record needs this field"),
                        new FallbackTemplateRecordRequiredCategoryRule("fallback template record needs a value"),
                        new FallbackTemplateRecordCodePrefixRule("REF"))));
    }
}
