package com.acme.finance.cashmgmt.cashposition.overrideitem;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CashPositionReviewViews {
    private CashPositionReviewViews() {}

    public static CashPositionReviewView toCashPositionReviewView(CashPositionReview item) {
        return new CashPositionReviewView(
                item.getCode(),
                item.getTitle(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isVisible()),
                item.getChecksum(),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CashPositionReviewView> toCashPositionReviewViews(List<CashPositionReview> items) {
        List<CashPositionReviewView> views = new ArrayList<>();
        for (CashPositionReview item : items) {
            views.add(toCashPositionReviewView(item));
        }
        return views;
    }

    public static double sumCashPositionReviewView(CashPositionReviewView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        return parsedRatio + parsedCost + (double) parsedGraceDays;
    }
}
