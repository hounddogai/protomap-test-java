package com.acme.finance.leasing.renewal.summary;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalScheduleBookingDateRangeRule(int min, int max) implements BatchedRenewalScheduleRule {
    @Override
    public List<String> check(BatchedRenewalSchedule item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
