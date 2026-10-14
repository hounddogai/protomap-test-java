package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReconciliationReservationViews {
    private ReconciliationReservationViews() {}

    public static ReconciliationReservationView toReconciliationReservationView(ReconciliationReservation item) {
        return new ReconciliationReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                item.getCountry(),
                item.getChannel(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getUnit(),
                Text.truncate(item.getTimezone(), 80),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReconciliationReservationView> toReconciliationReservationViews(List<ReconciliationReservation> items) {
        List<ReconciliationReservationView> views = new ArrayList<>();
        for (ReconciliationReservation item : items) {
            views.add(toReconciliationReservationView(item));
        }
        return views;
    }

    public static double sumReconciliationReservationView(ReconciliationReservationView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedExposure = Double.parseDouble(view.exposure());
        return parsedWeight + parsedExposure;
    }
}
