package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalScheduleCodeLengthRule(int maxLength) implements StrictRenewalScheduleRule {
    @Override
    public List<String> check(StrictRenewalSchedule item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
