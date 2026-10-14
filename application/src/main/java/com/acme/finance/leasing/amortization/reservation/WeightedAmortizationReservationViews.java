package com.acme.finance.leasing.amortization.reservation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedAmortizationReservationViews {
    private WeightedAmortizationReservationViews() {}

    public static WeightedAmortizationReservationView toWeightedAmortizationReservationView(WeightedAmortizationReservation item) {
        return new WeightedAmortizationReservationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getLimit()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBookingDate()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<WeightedAmortizationReservationView> toWeightedAmortizationReservationViews(List<WeightedAmortizationReservation> items) {
        List<WeightedAmortizationReservationView> views = new ArrayList<>();
        for (WeightedAmortizationReservation item : items) {
            views.add(toWeightedAmortizationReservationView(item));
        }
        return views;
    }

    public static double sumWeightedAmortizationReservationView(WeightedAmortizationReservationView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedLimit = Integer.parseInt(view.limit());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedCapacity + (double) parsedLimit + (double) parsedUpdatedAt;
    }
}
