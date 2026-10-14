package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public final class TemplateProposalRules {
    private TemplateProposalRules() {}

    public static TemplateProposalValidator defaultTemplateProposalValidator() {
        return new TemplateProposalValidator(
                new ArrayList<>(List.of(
                        new TemplateProposalCounterpartyLengthRule(80),
                        new TemplateProposalCodePrefixRule("ACM"),
                        new TemplateProposalLabelLengthRule(3600),
                        new TemplateProposalRequiredCounterpartyRule("template proposal needs a value"),
                        new TemplateProposalRequiredLabelRule("template proposal needs a value"),
                        new TemplateProposalAllowedNotesRule(new ArrayList<>(List.of("weighted", "global"))))));
    }
}
