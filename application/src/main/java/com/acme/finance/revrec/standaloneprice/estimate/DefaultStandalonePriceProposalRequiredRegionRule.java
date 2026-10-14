package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public record DefaultStandalonePriceProposalRequiredRegionRule(
        String message) implements DefaultStandalonePriceProposalRule {
    @Override
    public List<String> check(DefaultStandalonePriceProposal item) {
        if ("".equals(item.getRegion().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
