package com.acme.finance.taxops.taxlot.exception;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotReviewViews {
    private TaxLotReviewViews() {}

    public static TaxLotReviewView toTaxLotReviewView(TaxLotReview item) {
        return new TaxLotReviewView(
                item.getCode(),
                item.getName(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getSequence()),
                item.getCurrency(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotReviewView> toTaxLotReviewViews(List<TaxLotReview> items) {
        List<TaxLotReviewView> views = new ArrayList<>();
        for (TaxLotReview item : items) {
            views.add(toTaxLotReviewView(item));
        }
        return views;
    }

    public static double sumTaxLotReviewView(TaxLotReviewView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedGraceDays = Integer.parseInt(view.graceDaysText());
        double parsedRatio = Double.parseDouble(view.ratio());
        return (double) parsedSequence + (double) parsedGraceDays + parsedRatio;
    }
}
