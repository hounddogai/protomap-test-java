package com.acme.finance.revrec.contract.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveContractReservationViews {
    private AdaptiveContractReservationViews() {}

    public static AdaptiveContractReservationView toAdaptiveContractReservationView(AdaptiveContractReservation item) {
        return new AdaptiveContractReservationView(
                item.getCode(),
                item.getLabel(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                Integer.toString(item.getTenorDays()),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveContractReservationView> toAdaptiveContractReservationViews(List<AdaptiveContractReservation> items) {
        List<AdaptiveContractReservationView> views = new ArrayList<>();
        for (AdaptiveContractReservation item : items) {
            views.add(toAdaptiveContractReservationView(item));
        }
        return views;
    }

    public static double sumAdaptiveContractReservationView(AdaptiveContractReservationView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedTenorDays = Integer.parseInt(view.tenorDays());
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        return parsedAmount + (double) parsedTenorDays + (double) parsedBookingDate;
    }
}
