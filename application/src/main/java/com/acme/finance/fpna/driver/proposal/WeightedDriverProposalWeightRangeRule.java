package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverProposalWeightRangeRule(double min, double max) implements WeightedDriverProposalRule {
    @Override
    public List<String> check(WeightedDriverProposal item) {
        double value = item.getWeight();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("weight %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("weight %s is above %s", value, max));
        }
        return problems;
    }
}
