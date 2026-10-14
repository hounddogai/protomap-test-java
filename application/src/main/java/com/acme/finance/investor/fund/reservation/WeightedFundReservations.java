package com.acme.finance.investor.fund.reservation;

import java.util.ArrayList;

public final class WeightedFundReservations {
    private WeightedFundReservations() {}

    /** Starts a weighted fund reservation in status open. */
    public static WeightedFundReservation newWeightedFundReservation(String code, String title) {
        return new WeightedFundReservation(
                code,
                title,
                0.0,
                false,
                new ArrayList<>(),
                0.0,
                WeightedFundReservationStatus.OPEN);
    }
}
