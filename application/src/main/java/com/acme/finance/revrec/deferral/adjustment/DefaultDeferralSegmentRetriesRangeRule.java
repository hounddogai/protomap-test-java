package com.acme.finance.revrec.deferral.adjustment;

import java.util.ArrayList;
import java.util.List;

public record DefaultDeferralSegmentRetriesRangeRule(int min, int max) implements DefaultDeferralSegmentRule {
    @Override
    public List<String> check(DefaultDeferralSegment item) {
        int value = item.getRetries();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("retries %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("retries %s is above %s", value, max));
        }
        return problems;
    }
}
