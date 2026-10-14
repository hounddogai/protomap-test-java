package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StatutoryReturnBatchViews {
    private StatutoryReturnBatchViews() {}

    public static StatutoryReturnBatchView toStatutoryReturnBatchView(StatutoryReturnBatch item) {
        return new StatutoryReturnBatchView(
                item.getCode(),
                Text.truncate(item.getName(), 64),
                Integer.toString(item.getBatchSize()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getBookingDate()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                Integer.toString(item.getQuantity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StatutoryReturnBatchView> toStatutoryReturnBatchViews(List<StatutoryReturnBatch> items) {
        List<StatutoryReturnBatchView> views = new ArrayList<>();
        for (StatutoryReturnBatch item : items) {
            views.add(toStatutoryReturnBatchView(item));
        }
        return views;
    }

    public static double sumStatutoryReturnBatchView(StatutoryReturnBatchView view) {
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        double parsedMinimum = Double.parseDouble(view.minimum());
        int parsedBookingDate = Integer.parseInt(view.bookingDate());
        return (double) parsedBatchSize + parsedMinimum + (double) parsedBookingDate;
    }
}
