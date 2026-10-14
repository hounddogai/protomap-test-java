package com.acme.finance.investor.commitment.target;

import java.util.ArrayList;
import java.util.List;

public record ScheduledCommitmentThresholdTimezoneLengthRule(
        int maxLength) implements ScheduledCommitmentThresholdRule {
    @Override
    public List<String> check(ScheduledCommitmentThreshold item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
