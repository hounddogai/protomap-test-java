package com.acme.finance.regreport.submission.request;

import java.util.ArrayList;
import java.util.List;

public record SubmissionRequestWindowDaysRangeRule(int min, int max) implements SubmissionRequestRule {
    @Override
    public List<String> check(SubmissionRequest item) {
        int value = item.getWindowDays();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("window days %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
