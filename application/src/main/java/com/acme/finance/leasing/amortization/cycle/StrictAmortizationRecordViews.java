package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictAmortizationRecordViews {
    private StrictAmortizationRecordViews() {}

    public static StrictAmortizationRecordView toStrictAmortizationRecordView(StrictAmortizationRecord item) {
        return new StrictAmortizationRecordView(
                item.getCode(),
                Text.truncate(item.getTitle(), 64),
                item.getNotes(),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.isApproved()),
                item.getReviewer(),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictAmortizationRecordView> toStrictAmortizationRecordViews(List<StrictAmortizationRecord> items) {
        List<StrictAmortizationRecordView> views = new ArrayList<>();
        for (StrictAmortizationRecord item : items) {
            views.add(toStrictAmortizationRecordView(item));
        }
        return views;
    }

    public static double sumStrictAmortizationRecordView(StrictAmortizationRecordView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedRetries + (double) parsedQuantity + parsedBudget;
    }
}
