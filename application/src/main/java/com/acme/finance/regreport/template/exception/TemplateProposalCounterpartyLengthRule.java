package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateProposalCounterpartyLengthRule(int maxLength) implements TemplateProposalRule {
    @Override
    public List<String> check(TemplateProposal item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
