package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record ManualRenewalScheduleLocaleLengthRule(int maxLength) implements ManualRenewalScheduleRule {
    @Override
    public List<String> check(ManualRenewalSchedule item) {
        int size = item.getLocale().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("locale is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
