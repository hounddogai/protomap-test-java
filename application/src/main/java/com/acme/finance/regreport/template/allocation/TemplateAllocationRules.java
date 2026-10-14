package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public final class TemplateAllocationRules {
    private TemplateAllocationRules() {}

    public static TemplateAllocationValidator defaultTemplateAllocationValidator() {
        return new TemplateAllocationValidator(
                new ArrayList<>(List.of(
                        new TemplateAllocationRequiredTitleRule("template allocation needs this field"),
                        new TemplateAllocationCreatedAtRangeRule(120, 255),
                        new TemplateAllocationCodeLengthRule(64),
                        new TemplateAllocationRequiredCodeRule("template allocation needs this field"),
                        new TemplateAllocationTitleLengthRule(16),
                        new TemplateAllocationAttemptsRangeRule(120, 86400))));
    }
}
