package com.acme.finance.regreport.submission.target;

import java.util.ArrayList;
import java.util.List;

public record RollingSubmissionReservationRequiredCodeRule(String message) implements RollingSubmissionReservationRule {
    @Override
    public List<String> check(RollingSubmissionReservation item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
