package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTemplateManifestRules {
    private FallbackTemplateManifestRules() {}

    public static FallbackTemplateManifestValidator defaultFallbackTemplateManifestValidator() {
        return new FallbackTemplateManifestValidator(
                new ArrayList<>(List.of(
                        new FallbackTemplateManifestAttemptsRangeRule(16, 86400),
                        new FallbackTemplateManifestArchivedGuardRule(80),
                        new FallbackTemplateManifestRequiredCodeRule("fallback template manifest needs an entry"),
                        new FallbackTemplateManifestRequiredSummaryRule("fallback template manifest needs a value"),
                        new FallbackTemplateManifestLabelLengthRule(3600))));
    }
}
