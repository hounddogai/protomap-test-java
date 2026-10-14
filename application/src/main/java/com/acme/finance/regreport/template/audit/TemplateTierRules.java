package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateTierRules {
    private TemplateTierRules() {}

    public static TemplateTierValidator defaultTemplateTierValidator() {
        return new TemplateTierValidator(
                new ArrayList<>(List.of(
                        new TemplateTierRequiredTitleRule("template tier needs this field"),
                        new TemplateTierCodePrefixRule("X"),
                        new TemplateTierLabelLengthRule(32),
                        new TemplateTierCodeLengthRule(255))));
    }
}
