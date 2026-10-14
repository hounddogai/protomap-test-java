package com.acme.finance.investor.capitalcall.callestimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingCapitalCallEstimateViews {
    private PendingCapitalCallEstimateViews() {}

    public static PendingCapitalCallEstimateView toPendingCapitalCallEstimateView(PendingCapitalCallEstimate item) {
        return new PendingCapitalCallEstimateView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getReviewer(),
                Integer.toString(item.getBookingDate()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingCapitalCallEstimateView> toPendingCapitalCallEstimateViews(List<PendingCapitalCallEstimate> items) {
        List<PendingCapitalCallEstimateView> views = new ArrayList<>();
        for (PendingCapitalCallEstimate item : items) {
            views.add(toPendingCapitalCallEstimateView(item));
        }
        return views;
    }

    public static double sumPendingCapitalCallEstimateView(PendingCapitalCallEstimateView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedBookingDate;
    }
}
