package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public final class TemplateExceptionRules {
    private TemplateExceptionRules() {}

    public static TemplateExceptionValidator defaultTemplateExceptionValidator() {
        return new TemplateExceptionValidator(
                new ArrayList<>(List.of(
                        new TemplateExceptionAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new TemplateExceptionRequiredTitleRule("template exception needs an entry"),
                        new TemplateExceptionRequiredCodeRule("template exception needs this field"),
                        new TemplateExceptionTitleLengthRule(86400),
                        new TemplateExceptionValueDateRangeRule(255, 3600))));
    }
}
