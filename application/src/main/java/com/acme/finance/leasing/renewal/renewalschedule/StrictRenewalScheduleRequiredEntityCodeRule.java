package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalScheduleRequiredEntityCodeRule(String message) implements StrictRenewalScheduleRule {
    @Override
    public List<String> check(StrictRenewalSchedule item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
