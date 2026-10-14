package com.acme.finance.leasing.renewal.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingRenewalReviewViews {
    private PendingRenewalReviewViews() {}

    public static PendingRenewalReviewView toPendingRenewalReviewView(PendingRenewalReview item) {
        return new PendingRenewalReviewView(
                item.getCode(),
                item.getName(),
                Text.truncate(item.getSource(), 40),
                Text.truncate(item.getReviewer(), 80),
                item.getChecksum(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getRegion(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getLabel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingRenewalReviewView> toPendingRenewalReviewViews(List<PendingRenewalReview> items) {
        List<PendingRenewalReviewView> views = new ArrayList<>();
        for (PendingRenewalReview item : items) {
            views.add(toPendingRenewalReviewView(item));
        }
        return views;
    }

    public static double sumPendingRenewalReviewView(PendingRenewalReviewView view) {
        double parsedScore = Double.parseDouble(view.score());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return parsedScore + parsedInterestRate + parsedMaximum;
    }
}
