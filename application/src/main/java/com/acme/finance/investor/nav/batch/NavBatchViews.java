package com.acme.finance.investor.nav.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class NavBatchViews {
    private NavBatchViews() {}

    public static NavBatchView toNavBatchView(NavBatch item) {
        return new NavBatchView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                Integer.toString(item.getExpiresAt()),
                item.getSource(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getCountry(),
                Integer.toString(item.getBookingDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<NavBatchView> toNavBatchViews(List<NavBatch> items) {
        List<NavBatchView> views = new ArrayList<>();
        for (NavBatch item : items) {
            views.add(toNavBatchView(item));
        }
        return views;
    }

    public static double sumNavBatchView(NavBatchView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedAmount = Double.parseDouble(view.amount());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedExpiresAt + parsedAmount + (double) parsedBookingDate;
    }
}
