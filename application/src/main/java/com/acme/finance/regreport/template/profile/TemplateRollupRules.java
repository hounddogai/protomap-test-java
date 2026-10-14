package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public final class TemplateRollupRules {
    private TemplateRollupRules() {}

    public static TemplateRollupValidator defaultTemplateRollupValidator() {
        return new TemplateRollupValidator(
                new ArrayList<>(List.of(
                        new TemplateRollupAllowedInvoiceRefRule(new ArrayList<>(List.of("tiered", "legacy"))),
                        new TemplateRollupLabelLengthRule(16),
                        new TemplateRollupCodeLengthRule(255),
                        new TemplateRollupRequiredInvoiceRefRule("template rollup needs this field"),
                        new TemplateRollupRequiredCodeRule("template rollup needs a value"))));
    }
}
