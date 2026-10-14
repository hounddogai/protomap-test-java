package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record RatingProposalCodePrefixRule(String prefix) implements RatingProposalRule {
    @Override
    public List<String> check(RatingProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
