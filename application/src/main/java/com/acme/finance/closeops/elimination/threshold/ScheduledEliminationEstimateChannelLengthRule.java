package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledEliminationEstimateChannelLengthRule(int maxLength) implements ScheduledEliminationEstimateRule {
    @Override
    public List<String> check(ScheduledEliminationEstimate item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
