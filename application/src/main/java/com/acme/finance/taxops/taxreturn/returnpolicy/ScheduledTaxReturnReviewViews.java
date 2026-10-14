package com.acme.finance.taxops.taxreturn.returnpolicy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledTaxReturnReviewViews {
    private ScheduledTaxReturnReviewViews() {}

    public static ScheduledTaxReturnReviewView toScheduledTaxReturnReviewView(ScheduledTaxReturnReview item) {
        return new ScheduledTaxReturnReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getBatchSize()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledTaxReturnReviewView> toScheduledTaxReturnReviewViews(List<ScheduledTaxReturnReview> items) {
        List<ScheduledTaxReturnReviewView> views = new ArrayList<>();
        for (ScheduledTaxReturnReview item : items) {
            views.add(toScheduledTaxReturnReviewView(item));
        }
        return views;
    }

    public static double sumScheduledTaxReturnReviewView(ScheduledTaxReturnReviewView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return (double) parsedUpdatedAt + (double) parsedBatchSize;
    }
}
