package com.acme.finance.cashmgmt.forecast.summary;

import java.util.ArrayList;
import java.util.List;

public record ForecastReservationApprovedGuardRule(double limit) implements ForecastReservationRule {
    @Override
    public List<String> check(ForecastReservation item) {
        if (item.isApproved() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while approved", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
