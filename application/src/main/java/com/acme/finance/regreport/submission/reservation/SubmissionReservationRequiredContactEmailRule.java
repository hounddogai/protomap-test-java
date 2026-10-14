package com.acme.finance.regreport.submission.reservation;

import java.util.ArrayList;
import java.util.List;

public record SubmissionReservationRequiredContactEmailRule(String message) implements SubmissionReservationRule {
    @Override
    public List<String> check(SubmissionReservation item) {
        if ("".equals(item.getContactEmail().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
