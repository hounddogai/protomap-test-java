package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record RollingSubmissionReservationUpdatedAtRangeRule(
        int min,
        int max) implements RollingSubmissionReservationRule {
    @Override
    public List<String> check(RollingSubmissionReservation item) {
        int value = item.getUpdatedAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("updated at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
