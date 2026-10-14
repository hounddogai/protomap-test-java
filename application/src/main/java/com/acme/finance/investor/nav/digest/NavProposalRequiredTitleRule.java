package com.acme.finance.investor.nav.digest;

import java.util.ArrayList;
import java.util.List;

public record NavProposalRequiredTitleRule(String message) implements NavProposalRule {
    @Override
    public List<String> check(NavProposal item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
