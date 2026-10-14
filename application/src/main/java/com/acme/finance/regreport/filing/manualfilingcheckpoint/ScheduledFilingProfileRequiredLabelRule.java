package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingProfileRequiredLabelRule(String message) implements ScheduledFilingProfileRule {
    @Override
    public List<String> check(ScheduledFilingProfile item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
