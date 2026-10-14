package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceProposalQuantityRangeRule(int min, int max) implements StandalonePriceProposalRule {
    @Override
    public List<String> check(StandalonePriceProposal item) {
        int value = item.getQuantity();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("quantity %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
