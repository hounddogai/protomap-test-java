package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentProposalRatioRangeRule(double min, double max) implements GlobalCommitmentProposalRule {
    @Override
    public List<String> check(GlobalCommitmentProposal item) {
        double value = item.getRatio();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ratio %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ratio %s is above %s", value, max));
        }
        return problems;
    }
}
