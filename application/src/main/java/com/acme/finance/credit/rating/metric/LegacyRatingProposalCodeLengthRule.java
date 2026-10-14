package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public record LegacyRatingProposalCodeLengthRule(int maxLength) implements LegacyRatingProposalRule {
    @Override
    public List<String> check(LegacyRatingProposal item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
