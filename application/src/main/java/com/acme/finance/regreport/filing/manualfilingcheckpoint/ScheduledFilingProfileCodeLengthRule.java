package com.acme.finance.regreport.filing.manualfilingcheckpoint;

import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingProfileCodeLengthRule(int maxLength) implements ScheduledFilingProfileRule {
    @Override
    public List<String> check(ScheduledFilingProfile item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
