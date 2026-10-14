package com.acme.finance.credit.exposure.reservation;

import java.util.ArrayList;
import java.util.List;

public record ExposureReservationSegmentLengthRule(int maxLength) implements ExposureReservationRule {
    @Override
    public List<String> check(ExposureReservation item) {
        int size = item.getSegment().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("segment is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
