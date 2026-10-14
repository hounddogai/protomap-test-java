package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public final class PendingTemplateOverrideRules {
    private PendingTemplateOverrideRules() {}

    public static PendingTemplateOverrideValidator defaultPendingTemplateOverrideValidator() {
        return new PendingTemplateOverrideValidator(
                new ArrayList<>(List.of(
                        new PendingTemplateOverrideRequiredCodeRule("pending template override needs this field"),
                        new PendingTemplateOverrideTitleLengthRule(1000),
                        new PendingTemplateOverrideCodeLengthRule(86400),
                        new PendingTemplateOverrideRequiredTitleRule("pending template override needs a value"))));
    }
}
