package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public record LegacyRatingProposalCodePrefixRule(String prefix) implements LegacyRatingProposalRule {
    @Override
    public List<String> check(LegacyRatingProposal item) {
        if (!item.getCode().toUpperCase(Locale.ROOT).startsWith(prefix.toUpperCase(Locale.ROOT))) {
            return new ArrayList<>(List.of(String.format("code must start with %s", prefix)));
        }
        return new ArrayList<>();
    }
}
