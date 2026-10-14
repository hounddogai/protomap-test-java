package com.acme.finance.revrec.standaloneprice.pricequota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimaryStandalonePriceReviewViews {
    private PrimaryStandalonePriceReviewViews() {}

    public static PrimaryStandalonePriceReviewView toPrimaryStandalonePriceReviewView(PrimaryStandalonePriceReview item) {
        return new PrimaryStandalonePriceReviewView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                Text.truncate(item.getLedgerCode(), 80),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimaryStandalonePriceReviewView> toPrimaryStandalonePriceReviewViews(List<PrimaryStandalonePriceReview> items) {
        List<PrimaryStandalonePriceReviewView> views = new ArrayList<>();
        for (PrimaryStandalonePriceReview item : items) {
            views.add(toPrimaryStandalonePriceReviewView(item));
        }
        return views;
    }

    public static double sumPrimaryStandalonePriceReviewView(PrimaryStandalonePriceReviewView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedScore = Double.parseDouble(view.score());
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutesText());
        return (double) parsedPriority + parsedScore + (double) parsedDurationMinutes;
    }
}
