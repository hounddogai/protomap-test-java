package com.acme.finance.investor.nav.proposal;

import java.util.ArrayList;
import java.util.List;

public record LegacyNavProposalRateRangeRule(double min, double max) implements LegacyNavProposalRule {
    @Override
    public List<String> check(LegacyNavProposal item) {
        double value = item.getRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("rate %s is above %s", value, max));
        }
        return problems;
    }
}
