package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record ManualRenewalScheduleRequiredCodeRule(String message) implements ManualRenewalScheduleRule {
    @Override
    public List<String> check(ManualRenewalSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
