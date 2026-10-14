package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingProfileRequiredCodeRule(String message) implements ScheduledFilingProfileRule {
    @Override
    public List<String> check(ScheduledFilingProfile item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
