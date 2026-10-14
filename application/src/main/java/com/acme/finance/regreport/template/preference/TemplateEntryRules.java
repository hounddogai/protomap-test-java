package com.acme.finance.regreport.template.preference;

import java.util.ArrayList;
import java.util.List;

public final class TemplateEntryRules {
    private TemplateEntryRules() {}

    public static TemplateEntryValidator defaultTemplateEntryValidator() {
        return new TemplateEntryValidator(
                new ArrayList<>(List.of(
                        new TemplateEntryRequiredCodeRule("template entry needs a value"),
                        new TemplateEntryCodePrefixRule("X"),
                        new TemplateEntryLabelLengthRule(32))));
    }
}
