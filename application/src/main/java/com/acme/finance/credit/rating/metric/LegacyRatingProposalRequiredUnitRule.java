package com.acme.finance.credit.rating.metric;

import java.util.ArrayList;
import java.util.List;

public record LegacyRatingProposalRequiredUnitRule(String message) implements LegacyRatingProposalRule {
    @Override
    public List<String> check(LegacyRatingProposal item) {
        if ("".equals(item.getUnit().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
