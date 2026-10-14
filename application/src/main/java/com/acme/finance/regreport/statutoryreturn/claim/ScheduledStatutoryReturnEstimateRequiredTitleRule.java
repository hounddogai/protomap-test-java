package com.acme.finance.regreport.statutoryreturn.claim;

import java.util.ArrayList;
import java.util.List;

public record ScheduledStatutoryReturnEstimateRequiredTitleRule(
        String message) implements ScheduledStatutoryReturnEstimateRule {
    @Override
    public List<String> check(ScheduledStatutoryReturnEstimate item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
