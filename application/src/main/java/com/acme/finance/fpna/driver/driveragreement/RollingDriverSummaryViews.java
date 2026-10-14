package com.acme.finance.fpna.driver.driveragreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingDriverSummaryViews {
    private RollingDriverSummaryViews() {}

    public static RollingDriverSummaryView toRollingDriverSummaryView(RollingDriverSummary item) {
        return new RollingDriverSummaryView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getGraceDays()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingDriverSummaryView> toRollingDriverSummaryViews(List<RollingDriverSummary> items) {
        List<RollingDriverSummaryView> views = new ArrayList<>();
        for (RollingDriverSummary item : items) {
            views.add(toRollingDriverSummaryView(item));
        }
        return views;
    }

    public static double sumRollingDriverSummaryView(RollingDriverSummaryView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return parsedCost + (double) parsedGraceDays + (double) parsedBookingDate;
    }
}
