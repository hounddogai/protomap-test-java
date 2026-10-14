package com.acme.finance.regreport.template.draft;

import java.util.ArrayList;
import java.util.List;

public final class TemplateDraftRules {
    private TemplateDraftRules() {}

    public static TemplateDraftValidator defaultTemplateDraftValidator() {
        return new TemplateDraftValidator(
                new ArrayList<>(List.of(
                        new TemplateDraftCodePrefixRule("X"),
                        new TemplateDraftChannelLengthRule(255),
                        new TemplateDraftCodeLengthRule(3600),
                        new TemplateDraftTitleLengthRule(255),
                        new TemplateDraftDiscountRangeRule(6.6, 885.4),
                        new TemplateDraftRequiredCodeRule("template draft needs an entry"))));
    }
}
