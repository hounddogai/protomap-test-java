package com.acme.finance.investor.distribution.profile;

import java.util.ArrayList;
import java.util.List;

public record CappedDistributionProposalInterestRateRangeRule(
        double min,
        double max) implements CappedDistributionProposalRule {
    @Override
    public List<String> check(CappedDistributionProposal item) {
        double value = item.getInterestRate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("interest rate %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("interest rate %s is above %s", value, max));
        }
        return problems;
    }
}
