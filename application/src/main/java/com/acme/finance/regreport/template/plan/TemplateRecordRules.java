package com.acme.finance.regreport.template.plan;

import java.util.ArrayList;
import java.util.List;

public final class TemplateRecordRules {
    private TemplateRecordRules() {}

    public static TemplateRecordValidator defaultTemplateRecordValidator() {
        return new TemplateRecordValidator(
                new ArrayList<>(List.of(
                        new TemplateRecordCodeLengthRule(86400),
                        new TemplateRecordAllowedOwnerIdRule(new ArrayList<>()),
                        new TemplateRecordRequiredNameRule("template record needs a value"),
                        new TemplateRecordNameLengthRule(80),
                        new TemplateRecordCodePrefixRule("OPS"),
                        new TemplateRecordRequiredCodeRule("template record needs this field"))));
    }
}
