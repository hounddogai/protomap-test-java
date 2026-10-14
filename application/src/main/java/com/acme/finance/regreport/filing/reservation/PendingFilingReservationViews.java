package com.acme.finance.regreport.filing.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingFilingReservationViews {
    private PendingFilingReservationViews() {}

    public static PendingFilingReservationView toPendingFilingReservationView(PendingFilingReservation item) {
        return new PendingFilingReservationView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getLocale(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingFilingReservationView> toPendingFilingReservationViews(List<PendingFilingReservation> items) {
        List<PendingFilingReservationView> views = new ArrayList<>();
        for (PendingFilingReservation item : items) {
            views.add(toPendingFilingReservationView(item));
        }
        return views;
    }

    public static double sumPendingFilingReservationView(PendingFilingReservationView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedGraceDays + parsedDiscount + parsedTaxRate;
    }
}
