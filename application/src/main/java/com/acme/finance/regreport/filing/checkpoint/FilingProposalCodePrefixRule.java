package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record FilingProposalCodePrefixRule(String prefix) implements FilingProposalRule {
    @Override
    public List<String> check(FilingProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
