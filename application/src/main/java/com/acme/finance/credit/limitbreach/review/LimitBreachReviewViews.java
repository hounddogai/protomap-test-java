package com.acme.finance.credit.limitbreach.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachReviewViews {
    private LimitBreachReviewViews() {}

    public static LimitBreachReviewView toLimitBreachReviewView(LimitBreachReview item) {
        return new LimitBreachReviewView(
                item.getCode(),
                item.getLabel(),
                item.getChannel(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                item.getEntityCode(),
                item.getCounterparty(),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachReviewView> toLimitBreachReviewViews(List<LimitBreachReview> items) {
        List<LimitBreachReviewView> views = new ArrayList<>();
        for (LimitBreachReview item : items) {
            views.add(toLimitBreachReviewView(item));
        }
        return views;
    }

    public static double sumLimitBreachReviewView(LimitBreachReviewView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return (double) parsedQuantity + parsedFloorValue + (double) parsedBatchSize;
    }
}
