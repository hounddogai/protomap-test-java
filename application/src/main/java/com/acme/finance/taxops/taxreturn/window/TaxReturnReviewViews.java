package com.acme.finance.taxops.taxreturn.window;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnReviewViews {
    private TaxReturnReviewViews() {}

    public static TaxReturnReviewView toTaxReturnReviewView(TaxReturnReview item) {
        return new TaxReturnReviewView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getUnit(),
                String.valueOf(item.isActive()),
                Integer.toString(item.getCreatedAt()),
                Integer.toString(item.getLimit()),
                item.getExternalRef(),
                item.getOwnerId(),
                item.getTitle(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxReturnReviewView> toTaxReturnReviewViews(List<TaxReturnReview> items) {
        List<TaxReturnReviewView> views = new ArrayList<>();
        for (TaxReturnReview item : items) {
            views.add(toTaxReturnReviewView(item));
        }
        return views;
    }

    public static double sumTaxReturnReviewView(TaxReturnReviewView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRateText());
        int parsedCreatedAt = Integer.parseInt(view.createdAtText());
        int parsedLimit = Integer.parseInt(view.limit());
        return parsedInterestRate + (double) parsedCreatedAt + (double) parsedLimit;
    }
}
