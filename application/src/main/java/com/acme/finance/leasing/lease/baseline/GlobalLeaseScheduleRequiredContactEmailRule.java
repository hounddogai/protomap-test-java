package com.acme.finance.leasing.lease.baseline;

import java.util.ArrayList;
import java.util.List;

public record GlobalLeaseScheduleRequiredContactEmailRule(String message) implements GlobalLeaseScheduleRule {
    @Override
    public List<String> check(GlobalLeaseSchedule item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
