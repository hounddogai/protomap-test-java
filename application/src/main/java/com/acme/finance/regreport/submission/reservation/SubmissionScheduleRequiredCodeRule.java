package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionScheduleRequiredCodeRule(String message) implements SubmissionScheduleRule {
    @Override
    public List<String> check(SubmissionSchedule item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
