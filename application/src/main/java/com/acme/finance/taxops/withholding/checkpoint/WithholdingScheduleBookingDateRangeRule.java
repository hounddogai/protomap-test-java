package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record WithholdingScheduleBookingDateRangeRule(int min, int max) implements WithholdingScheduleRule {
    @Override
    public List<String> check(WithholdingSchedule item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
