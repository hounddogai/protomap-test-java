package com.acme.finance.credit.rating.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedRatingAdjustmentViews {
    private BatchedRatingAdjustmentViews() {}

    public static BatchedRatingAdjustmentView toBatchedRatingAdjustmentView(BatchedRatingAdjustment item) {
        return new BatchedRatingAdjustmentView(
                item.getCode(),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getWindowDays()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.isActive()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedRatingAdjustmentView> toBatchedRatingAdjustmentViews(List<BatchedRatingAdjustment> items) {
        List<BatchedRatingAdjustmentView> views = new ArrayList<>();
        for (BatchedRatingAdjustment item : items) {
            views.add(toBatchedRatingAdjustmentView(item));
        }
        return views;
    }

    public static double sumBatchedRatingAdjustmentView(BatchedRatingAdjustmentView view) {
        int parsedWindowDays = Integer.parseInt(view.windowDaysText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return (double) parsedWindowDays + parsedCeiling + parsedInterestRate;
    }
}
