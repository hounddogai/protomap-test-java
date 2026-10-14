package com.acme.finance.revrec.deferral.assignment;

import java.util.ArrayList;
import java.util.List;

public record FallbackDeferralBundleEndsAtRangeRule(int min, int max) implements FallbackDeferralBundleRule {
    @Override
    public List<String> check(FallbackDeferralBundle item) {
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
