package com.acme.finance.taxops.taxlot.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxLotReservationViews {
    private ScheduledTaxLotReservationViews() {}

    public static ScheduledTaxLotReservationView toScheduledTaxLotReservationView(ScheduledTaxLotReservation item) {
        return new ScheduledTaxLotReservationView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getEntityCode(), 120),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getCountry(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxLotReservationView> toScheduledTaxLotReservationViews(List<ScheduledTaxLotReservation> items) {
        List<ScheduledTaxLotReservationView> views = new ArrayList<>();
        for (ScheduledTaxLotReservation item : items) {
            views.add(toScheduledTaxLotReservationView(item));
        }
        return views;
    }

    public static double sumScheduledTaxLotReservationView(ScheduledTaxLotReservationView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedMargin = Double.parseDouble(view.marginText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedGraceDays + parsedMargin + (double) parsedCreatedAt;
    }
}
