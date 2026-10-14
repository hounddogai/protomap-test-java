package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingScheduleLabelLengthRule(int maxLength) implements AdaptiveFilingScheduleRule {
    @Override
    public List<String> check(AdaptiveFilingSchedule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
