package com.acme.finance.fpna.driver.request;

import java.util.ArrayList;
import java.util.List;

public record GlobalDriverNoticeBookingDateRangeRule(int min, int max) implements GlobalDriverNoticeRule {
    @Override
    public List<String> check(GlobalDriverNotice item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
