package com.acme.finance.regreport.template.templateaudit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateSlotRules {
    private TemplateSlotRules() {}

    public static TemplateSlotValidator defaultTemplateSlotValidator() {
        return new TemplateSlotValidator(
                new ArrayList<>(List.of(
                        new TemplateSlotNameLengthRule(80),
                        new TemplateSlotCodeLengthRule(86400),
                        new TemplateSlotAllowedInvoiceRefRule(new ArrayList<>(List.of("global"))),
                        new TemplateSlotUpdatedAtRangeRule(32, 3600),
                        new TemplateSlotRequiredNameRule("template slot needs this field"),
                        new TemplateSlotRequiredTitleRule("template slot needs an entry"))));
    }
}
