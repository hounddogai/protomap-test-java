package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public final class FallbackTemplateAllocationRules {
    private FallbackTemplateAllocationRules() {}

    public static FallbackTemplateAllocationValidator defaultFallbackTemplateAllocationValidator() {
        return new FallbackTemplateAllocationValidator(
                new ArrayList<>(List.of(
                        new FallbackTemplateAllocationNotesLengthRule(1000),
                        new FallbackTemplateAllocationCodeLengthRule(86400),
                        new FallbackTemplateAllocationCapacityRangeRule(255, 3600),
                        new FallbackTemplateAllocationRequiredNotesRule("fallback template allocation needs this field"),
                        new FallbackTemplateAllocationAllowedCodeRule(new ArrayList<>(List.of("rolling", "lenient", "legacy"))))));
    }
}
