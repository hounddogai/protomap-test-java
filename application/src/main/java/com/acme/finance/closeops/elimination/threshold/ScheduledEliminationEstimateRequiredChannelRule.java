package com.acme.finance.closeops.elimination.threshold;

import java.util.ArrayList;
import java.util.List;

public record ScheduledEliminationEstimateRequiredChannelRule(
        String message) implements ScheduledEliminationEstimateRule {
    @Override
    public List<String> check(ScheduledEliminationEstimate item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
