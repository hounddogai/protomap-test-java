package com.acme.finance.regreport.filing.metric;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveFilingScheduleRequiredCodeRule(String message) implements AdaptiveFilingScheduleRule {
    @Override
    public List<String> check(AdaptiveFilingSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
