package com.acme.finance.taxops.taxreturn.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyTaxReturnReviewViews {
    private LegacyTaxReturnReviewViews() {}

    public static LegacyTaxReturnReviewView toLegacyTaxReturnReviewView(LegacyTaxReturnReview item) {
        return new LegacyTaxReturnReviewView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Integer.toString(item.getPriority()),
                item.getFiscalPeriod(),
                item.getDescription(),
                Integer.toString(item.getValueDate()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyTaxReturnReviewView> toLegacyTaxReturnReviewViews(List<LegacyTaxReturnReview> items) {
        List<LegacyTaxReturnReviewView> views = new ArrayList<>();
        for (LegacyTaxReturnReview item : items) {
            views.add(toLegacyTaxReturnReviewView(item));
        }
        return views;
    }

    public static double sumLegacyTaxReturnReviewView(LegacyTaxReturnReviewView view) {
        double parsedCost = Double.parseDouble(view.cost());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedValueDate = Integer.parseInt(view.valueDate());
        return parsedCost + (double) parsedPriority + (double) parsedValueDate;
    }
}
