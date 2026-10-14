package com.acme.finance.credit.rating.threshold;

import java.util.ArrayList;
import java.util.List;

public record RatingProposalQuantityRangeRule(int min, int max) implements RatingProposalRule {
    @Override
    public List<String> check(RatingProposal item) {
        int value = item.getQuantity();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("quantity %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("quantity %s is above %s", value, max));
        }
        return problems;
    }
}
