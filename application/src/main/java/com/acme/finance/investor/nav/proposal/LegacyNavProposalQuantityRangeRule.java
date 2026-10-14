package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record LegacyNavProposalQuantityRangeRule(int min, int max) implements LegacyNavProposalRule {
    @Override
    public List<String> check(LegacyNavProposal item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
