package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionProposalValueDateRangeRule(
        int min,
        int max) implements PrimaryDistributionProposalRule {
    @Override
    public List<String> check(PrimaryDistributionProposal item) {
        int value = item.getValueDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("value date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("value date %s is above %s", value, max));
        }
        return problems;
    }
}
