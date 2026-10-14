package com.acme.finance.revrec.deferral.deferralestimate;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralEstimateEndsAtRangeRule(int min, int max) implements AdaptiveDeferralEstimateRule {
    @Override
    public List<String> check(AdaptiveDeferralEstimate item) {
        int value = item.getEndsAt();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("ends at %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("ends at %s is above %s", value, max));
        }
        return problems;
    }
}
