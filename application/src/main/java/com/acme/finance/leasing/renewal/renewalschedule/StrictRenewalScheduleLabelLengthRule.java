package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalScheduleLabelLengthRule(int maxLength) implements StrictRenewalScheduleRule {
    @Override
    public List<String> check(StrictRenewalSchedule item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
