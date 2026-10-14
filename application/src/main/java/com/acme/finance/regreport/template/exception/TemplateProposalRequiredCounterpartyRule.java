package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;

public record TemplateProposalRequiredCounterpartyRule(String message) implements TemplateProposalRule {
    @Override
    public List<String> check(TemplateProposal item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
