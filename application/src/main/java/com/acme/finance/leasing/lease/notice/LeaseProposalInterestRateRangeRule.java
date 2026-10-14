package com.acme.finance.leasing.lease.notice;

import java.util.ArrayList;
import java.util.List;

public record LeaseProposalInterestRateRangeRule(double min, double max) implements LeaseProposalRule {
    @Override
    public List<String> check(LeaseProposal item) {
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
