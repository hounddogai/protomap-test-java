package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceProposalApprovalLimitRangeRule(
        double min,
        double max) implements StandalonePriceProposalRule {
    @Override
    public List<String> check(StandalonePriceProposal item) {
        double value = item.getApprovalLimit();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("approval limit %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
