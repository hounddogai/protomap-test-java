package com.acme.finance.regreport.template.estimate;

import java.util.ArrayList;
import java.util.List;

public final class TemplateTargetRules {
    private TemplateTargetRules() {}

    public static TemplateTargetValidator defaultTemplateTargetValidator() {
        return new TemplateTargetValidator(
                new ArrayList<>(List.of(
                        new TemplateTargetCodePrefixRule("Q"),
                        new TemplateTargetAllowedCodeRule(new ArrayList<>(List.of("weighted", "capped", "scheduled"))),
                        new TemplateTargetMarginRangeRule(1.3, 3809.6),
                        new TemplateTargetRequiredTitleRule("template target needs this field"))));
    }
}
