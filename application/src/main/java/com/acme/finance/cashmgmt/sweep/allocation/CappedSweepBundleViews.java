package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedSweepBundleViews {
    private CappedSweepBundleViews() {}

    public static CappedSweepBundleView toCappedSweepBundleView(CappedSweepBundle item) {
        return new CappedSweepBundleView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getChannel(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getDurationMinutes()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getCounterparty(),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedSweepBundleView> toCappedSweepBundleViews(List<CappedSweepBundle> items) {
        List<CappedSweepBundleView> views = new ArrayList<>();
        for (CappedSweepBundle item : items) {
            views.add(toCappedSweepBundleView(item));
        }
        return views;
    }

    public static double sumCappedSweepBundleView(CappedSweepBundleView view) {
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        return parsedMinimum + (double) parsedBookingDate + (double) parsedDurationMinutes;
    }
}
