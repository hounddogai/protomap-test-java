package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public final class TemplateScoreRules {
    private TemplateScoreRules() {}

    public static TemplateScoreValidator defaultTemplateScoreValidator() {
        return new TemplateScoreValidator(
                new ArrayList<>(List.of(
                        new TemplateScoreSourceLengthRule(86400),
                        new TemplateScoreCodePrefixRule("REF"),
                        new TemplateScoreRequiredTitleRule("template score needs this field"),
                        new TemplateScoreCodeLengthRule(3600),
                        new TemplateScorePrincipalRangeRule(6.7, 4766.3))));
    }
}
