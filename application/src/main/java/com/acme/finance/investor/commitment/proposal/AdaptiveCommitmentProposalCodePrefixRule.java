package com.acme.finance.investor.commitment.proposal;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record AdaptiveCommitmentProposalCodePrefixRule(String prefix) implements AdaptiveCommitmentProposalRule {
    @Override
    public List<String> check(AdaptiveCommitmentProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
