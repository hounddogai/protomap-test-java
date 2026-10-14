package com.acme.finance.investor.distribution.proposal;

import java.util.ArrayList;
import java.util.List;

public record PrimaryDistributionProposalApprovalLimitRangeRule(
        double min,
        double max) implements PrimaryDistributionProposalRule {
    @Override
    public List<String> check(PrimaryDistributionProposal item) {
        double value = item.getApprovalLimit();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("approval limit %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("approval limit %s is above %s", value, max));
        }
        return problems;
    }
}
