package com.acme.finance.fpna.driver.proposal;

import java.util.ArrayList;
import java.util.List;

public record WeightedDriverProposalFloorValueRangeRule(double min, double max) implements WeightedDriverProposalRule {
    @Override
    public List<String> check(WeightedDriverProposal item) {
        double value = item.getFloorValue();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("floor value %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("floor value %s is above %s", value, max));
        }
        return problems;
    }
}
