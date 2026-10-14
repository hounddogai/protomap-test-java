package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledConsolidationReservationViews {
    private ScheduledConsolidationReservationViews() {}

    public static ScheduledConsolidationReservationView toScheduledConsolidationReservationView(ScheduledConsolidationReservation item) {
        return new ScheduledConsolidationReservationView(
                item.getCode(),
                item.getLabel(),
                item.getLedgerCode(),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                Text.truncate(item.getCostCenter(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledConsolidationReservationView> toScheduledConsolidationReservationViews(List<ScheduledConsolidationReservation> items) {
        List<ScheduledConsolidationReservationView> views = new ArrayList<>();
        for (ScheduledConsolidationReservation item : items) {
            views.add(toScheduledConsolidationReservationView(item));
        }
        return views;
    }

    public static double sumScheduledConsolidationReservationView(ScheduledConsolidationReservationView view) {
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return parsedFxRate;
    }
}
