package com.acme.finance.investor.commitment.reservation;

import java.util.ArrayList;
import java.util.List;

public record GlobalCommitmentProposalScoreRangeRule(double min, double max) implements GlobalCommitmentProposalRule {
    @Override
    public List<String> check(GlobalCommitmentProposal item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
