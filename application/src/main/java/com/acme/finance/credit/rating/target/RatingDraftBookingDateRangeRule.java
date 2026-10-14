package com.acme.finance.credit.rating.target;

import java.util.ArrayList;
import java.util.List;

public record RatingDraftBookingDateRangeRule(int min, int max) implements RatingDraftRule {
    @Override
    public List<String> check(RatingDraft item) {
        int value = item.getBookingDate();
        List<String> problems = new ArrayList<>();
        if (value < min) {
            problems.add(String.format("booking date %s is below %s", value, min));
        }
        if (value > max) {
            problems.add(String.format("booking date %s is above %s", value, max));
        }
        return problems;
    }
}
