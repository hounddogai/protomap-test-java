package com.acme.finance.regreport.filing.baseline;

import java.util.ArrayList;
import java.util.List;

public record FallbackFilingScheduleSummaryLengthRule(int maxLength) implements FallbackFilingScheduleRule {
    @Override
    public List<String> check(FallbackFilingSchedule item) {
        int size = item.getSummary().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("summary is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
