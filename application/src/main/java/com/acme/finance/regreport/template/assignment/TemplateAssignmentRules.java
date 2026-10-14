package com.acme.finance.regreport.template.assignment;

import java.util.ArrayList;
import java.util.List;

public final class TemplateAssignmentRules {
    private TemplateAssignmentRules() {}

    public static TemplateAssignmentValidator defaultTemplateAssignmentValidator() {
        return new TemplateAssignmentValidator(
                new ArrayList<>(List.of(
                        new TemplateAssignmentFloorValueRangeRule(8.4, 4499.8),
                        new TemplateAssignmentRequiredCodeRule("template assignment needs a value"),
                        new TemplateAssignmentCodeLengthRule(64),
                        new TemplateAssignmentWeightRangeRule(1.1, 2816.9),
                        new TemplateAssignmentRequiredLocaleRule("template assignment needs an entry"),
                        new TemplateAssignmentLocaleLengthRule(64))));
    }
}
