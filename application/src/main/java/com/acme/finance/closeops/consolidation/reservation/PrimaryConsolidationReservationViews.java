package com.acme.finance.closeops.consolidation.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryConsolidationReservationViews {
    private PrimaryConsolidationReservationViews() {}

    public static PrimaryConsolidationReservationView toPrimaryConsolidationReservationView(PrimaryConsolidationReservation item) {
        return new PrimaryConsolidationReservationView(
                item.getCode(),
                item.getName(),
                item.getGlAccount(),
                item.getFiscalPeriod(),
                String.valueOf(item.isActive()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Text.truncate(item.getSource(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryConsolidationReservationView> toPrimaryConsolidationReservationViews(List<PrimaryConsolidationReservation> items) {
        List<PrimaryConsolidationReservationView> views = new ArrayList<>();
        for (PrimaryConsolidationReservation item : items) {
            views.add(toPrimaryConsolidationReservationView(item));
        }
        return views;
    }

    public static double sumPrimaryConsolidationReservationView(PrimaryConsolidationReservationView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedFloorValue + parsedTaxRate;
    }
}
