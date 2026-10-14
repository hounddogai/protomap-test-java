package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public record LegacyRatingProposalRequiredCodeRule(String message) implements LegacyRatingProposalRule {
    @Override
    public List<String> check(LegacyRatingProposal item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
