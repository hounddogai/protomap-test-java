package com.acme.finance.regreport.template.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record TemplateProposalCodePrefixRule(String prefix) implements TemplateProposalRule {
    @Override
    public List<String> check(TemplateProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
