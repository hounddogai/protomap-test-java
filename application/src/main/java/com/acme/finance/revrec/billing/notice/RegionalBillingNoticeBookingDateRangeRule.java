package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;

public record RegionalBillingNoticeBookingDateRangeRule(int min, int max) implements RegionalBillingNoticeRule {
    @Override
    public List<String> check(RegionalBillingNotice item) {
        int value = item.getBookingDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("booking date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
