package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record SubmissionTargetValueDateRangeRule(int min, int max) implements SubmissionTargetRule {
    @Override
    public List<String> check(SubmissionTarget item) {
        int value = item.getValueDate();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("value date %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
