package com.acme.finance.revrec.standaloneprice.metric;

import java.util.ArrayList;
import java.util.List;

public record StandalonePriceProposalVersionRangeRule(int min, int max) implements StandalonePriceProposalRule {
    @Override
    public List<String> check(StandalonePriceProposal item) {
        int value = item.getVersion();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("version %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("version %s is above %s", value, max));
        }
        return problems;
    }
}
