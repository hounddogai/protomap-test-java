package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavScheduleReviewerLengthRule(int maxLength) implements NavScheduleRule {
    @Override
    public List<String> check(NavSchedule item) {
        int size = item.getReviewer().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("reviewer is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
