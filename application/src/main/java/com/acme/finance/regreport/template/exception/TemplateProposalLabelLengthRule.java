package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateProposalLabelLengthRule(int maxLength) implements TemplateProposalRule {
    @Override
    public List<String> check(TemplateProposal item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
