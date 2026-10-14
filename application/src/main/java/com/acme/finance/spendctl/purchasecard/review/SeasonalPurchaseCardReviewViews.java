package com.acme.finance.spendctl.purchasecard.review;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalPurchaseCardReviewViews {
    private SeasonalPurchaseCardReviewViews() {}

    public static SeasonalPurchaseCardReviewView toSeasonalPurchaseCardReviewView(SeasonalPurchaseCardReview item) {
        return new SeasonalPurchaseCardReviewView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getUpdatedAt()),
                item.getCountry(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SeasonalPurchaseCardReviewView> toSeasonalPurchaseCardReviewViews(List<SeasonalPurchaseCardReview> items) {
        List<SeasonalPurchaseCardReviewView> views = new ArrayList<>();
        for (SeasonalPurchaseCardReview item : items) {
            views.add(toSeasonalPurchaseCardReviewView(item));
        }
        return views;
    }

    public static double sumSeasonalPurchaseCardReviewView(SeasonalPurchaseCardReviewView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedAmount = Double.parseDouble(view.amount());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedQuantity + parsedAmount + parsedCeiling;
    }
}
