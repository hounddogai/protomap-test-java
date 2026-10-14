package com.acme.finance.fpna.headcountplan.ledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanCheckpointInterestRateRangeRule(
        double min,
        double max) implements HeadcountPlanCheckpointRule {
    @Override
    public List<String> check(HeadcountPlanCheckpoint item) {
        double value = item.getInterestRate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("interest rate %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
