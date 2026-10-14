package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverProposalStartsAtRangeRule(int min, int max) implements WeightedDriverProposalRule {
    @Override
    public List<String> check(WeightedDriverProposal item) {
        int value = item.getStartsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("starts at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("starts at %s is above %s", value, max));
        }
        return problems;
    }
}
