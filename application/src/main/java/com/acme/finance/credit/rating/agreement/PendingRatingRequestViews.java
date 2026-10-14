package com.acme.finance.credit.rating.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRatingRequestViews {
    private PendingRatingRequestViews() {}

    public static PendingRatingRequestView toPendingRatingRequestView(PendingRatingRequest item) {
        return new PendingRatingRequestView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                item.getRegion(),
                Integer.toString(item.getWindowDays()),
                item.getCounterparty(),
                Integer.toString(item.getStartsAt()),
                item.getReviewer(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingRatingRequestView> toPendingRatingRequestViews(List<PendingRatingRequest> items) {
        List<PendingRatingRequestView> views = new ArrayList<>();
        for (PendingRatingRequest item : items) {
            views.add(toPendingRatingRequestView(item));
        }
        return views;
    }

    public static double sumPendingRatingRequestView(PendingRatingRequestView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDays());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedWindowDays + (double) parsedStartsAt + parsedTaxRate;
    }
}
