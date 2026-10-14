package com.acme.finance.closeops.consolidation.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationReservationViews {
    private ConsolidationReservationViews() {}

    public static ConsolidationReservationView toConsolidationReservationView(ConsolidationReservation item) {
        return new ConsolidationReservationView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getRetries()),
                item.getNotes(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                item.getCounterparty(),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationReservationView> toConsolidationReservationViews(List<ConsolidationReservation> items) {
        List<ConsolidationReservationView> views = new ArrayList<>();
        for (ConsolidationReservation item : items) {
            views.add(toConsolidationReservationView(item));
        }
        return views;
    }

    public static double sumConsolidationReservationView(ConsolidationReservationView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMargin = Double.parseDouble(view.marginText());
        return (double) parsedRetries + parsedMargin;
    }
}
