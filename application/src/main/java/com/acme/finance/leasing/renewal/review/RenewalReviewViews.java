package com.acme.finance.leasing.renewal.review;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalReviewViews {
    private RenewalReviewViews() {}

    public static RenewalReviewView toRenewalReviewView(RenewalReview item) {
        return new RenewalReviewView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getQuantity()),
                Text.truncate(item.getName(), 120),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getNotes(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getAttempts()),
                String.valueOf(item.isVisible()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalReviewView> toRenewalReviewViews(List<RenewalReview> items) {
        List<RenewalReviewView> views = new ArrayList<>();
        for (RenewalReview item : items) {
            views.add(toRenewalReviewView(item));
        }
        return views;
    }

    public static double sumRenewalReviewView(RenewalReviewView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        return (double) parsedQuantity + (double) parsedRevision + parsedMaximum;
    }
}
