package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateAuditRules {
    private TemplateAuditRules() {}

    public static TemplateAuditValidator defaultTemplateAuditValidator() {
        return new TemplateAuditValidator(
                new ArrayList<>(List.of(
                        new TemplateAuditAllowedCodeRule(new ArrayList<>(List.of("regional"))),
                        new TemplateAuditCodeLengthRule(255),
                        new TemplateAuditRequiredNameRule("template audit needs a value"))));
    }
}
