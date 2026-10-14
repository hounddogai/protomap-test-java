package com.acme.finance.closeops.elimination.draft;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record CappedEliminationProposalCodePrefixRule(String prefix) implements CappedEliminationProposalRule {
    @Override
    public List<String> check(CappedEliminationProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
