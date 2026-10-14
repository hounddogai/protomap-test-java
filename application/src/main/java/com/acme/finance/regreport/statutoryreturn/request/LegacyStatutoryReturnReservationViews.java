package com.acme.finance.regreport.statutoryreturn.request;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyStatutoryReturnReservationViews {
    private LegacyStatutoryReturnReservationViews() {}

    public static LegacyStatutoryReturnReservationView toLegacyStatutoryReturnReservationView(LegacyStatutoryReturnReservation item) {
        return new LegacyStatutoryReturnReservationView(
                item.getCode(),
                item.getName(),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyStatutoryReturnReservationView> toLegacyStatutoryReturnReservationViews(List<LegacyStatutoryReturnReservation> items) {
        List<LegacyStatutoryReturnReservationView> views = new ArrayList<>();
        for (LegacyStatutoryReturnReservation item : items) {
            views.add(toLegacyStatutoryReturnReservationView(item));
        }
        return views;
    }

    public static double sumLegacyStatutoryReturnReservationView(LegacyStatutoryReturnReservationView view) {
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedFxRate = Double.parseDouble(view.fxRateText());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedMaximum + parsedFxRate + parsedBudget;
    }
}
