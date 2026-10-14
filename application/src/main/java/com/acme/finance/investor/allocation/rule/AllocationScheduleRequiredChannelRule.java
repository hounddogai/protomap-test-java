package com.acme.finance.investor.allocation.rule;

import java.util.ArrayList;
import java.util.List;

public record AllocationScheduleRequiredChannelRule(String message) implements AllocationScheduleRule {
    @Override
    public List<String> check(AllocationSchedule item) {
        if ("".equals(item.getChannel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
