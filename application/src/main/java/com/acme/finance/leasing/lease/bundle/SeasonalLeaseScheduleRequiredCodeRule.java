package com.acme.finance.leasing.lease.bundle;

import java.util.ArrayList;
import java.util.List;

public record SeasonalLeaseScheduleRequiredCodeRule(String message) implements SeasonalLeaseScheduleRule {
    @Override
    public List<String> check(SeasonalLeaseSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
