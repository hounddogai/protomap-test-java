package com.acme.finance.regreport.template.policy;

import java.util.ArrayList;
import java.util.List;

public final class PendingTemplateDraftRules {
    private PendingTemplateDraftRules() {}

    public static PendingTemplateDraftValidator defaultPendingTemplateDraftValidator() {
        return new PendingTemplateDraftValidator(
                new ArrayList<>(List.of(
                        new PendingTemplateDraftChannelLengthRule(120),
                        new PendingTemplateDraftRequiredCodeRule("pending template draft needs this field"),
                        new PendingTemplateDraftCodePrefixRule("ACM"),
                        new PendingTemplateDraftAllowedCodeRule(new ArrayList<>(List.of("global", "weighted"))),
                        new PendingTemplateDraftTitleLengthRule(120),
                        new PendingTemplateDraftCodeLengthRule(80))));
    }
}
