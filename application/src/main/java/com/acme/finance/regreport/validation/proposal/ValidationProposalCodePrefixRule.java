package com.acme.finance.regreport.validation.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record ValidationProposalCodePrefixRule(String prefix) implements ValidationProposalRule {
    @Override
    public List<String> check(ValidationProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
