package com.acme.finance.investor.nav.budget;

import java.util.ArrayList;
import java.util.List;

public record NavScheduleRequiredReviewerRule(String message) implements NavScheduleRule {
    @Override
    public List<String> check(NavSchedule item) {
        if ("".equals(item.getReviewer().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
