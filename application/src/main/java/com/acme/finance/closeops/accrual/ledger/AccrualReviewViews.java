package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AccrualReviewViews {
    private AccrualReviewViews() {}

    public static AccrualReviewView toAccrualReviewView(AccrualReview item) {
        return new AccrualReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AccrualReviewView> toAccrualReviewViews(List<AccrualReview> items) {
        List<AccrualReviewView> views = new ArrayList<>();
        for (AccrualReview item : items) {
            views.add(toAccrualReviewView(item));
        }
        return views;
    }

    public static double sumAccrualReviewView(AccrualReviewView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return parsedWeight + parsedThreshold + parsedTaxRate;
    }
}
