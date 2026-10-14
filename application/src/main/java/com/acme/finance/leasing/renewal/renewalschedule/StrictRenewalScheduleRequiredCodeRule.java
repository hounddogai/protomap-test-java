package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalScheduleRequiredCodeRule(String message) implements StrictRenewalScheduleRule {
    @Override
    public List<String> check(StrictRenewalSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
