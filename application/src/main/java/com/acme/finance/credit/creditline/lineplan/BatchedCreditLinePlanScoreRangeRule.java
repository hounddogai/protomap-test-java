package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public record BatchedCreditLinePlanScoreRangeRule(double min, double max) implements BatchedCreditLinePlanRule {
    @Override
    public List<String> check(BatchedCreditLinePlan item) {
        double value = item.getScore();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("score %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
