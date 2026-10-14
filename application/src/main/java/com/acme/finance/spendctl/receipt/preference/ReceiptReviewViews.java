package com.acme.finance.spendctl.receipt.preference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ReceiptReviewViews {
    private ReceiptReviewViews() {}

    public static ReceiptReviewView toReceiptReviewView(ReceiptReview item) {
        return new ReceiptReviewView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getAttempts()),
                item.getEntityCode(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ReceiptReviewView> toReceiptReviewViews(List<ReceiptReview> items) {
        List<ReceiptReviewView> views = new ArrayList<>();
        for (ReceiptReview item : items) {
            views.add(toReceiptReviewView(item));
        }
        return views;
    }

    public static double sumReceiptReviewView(ReceiptReviewView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        double parsedExposure = Double.parseDouble(view.exposureText());
        return (double) parsedVersion + (double) parsedAttempts + parsedExposure;
    }
}
