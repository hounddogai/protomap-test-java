package com.acme.finance.regreport.statutoryreturn.draft;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnScoreBookingDateRangeRule(int min, int max) implements StatutoryReturnScoreRule {
    @Override
    public List<String> check(StatutoryReturnScore item) {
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
