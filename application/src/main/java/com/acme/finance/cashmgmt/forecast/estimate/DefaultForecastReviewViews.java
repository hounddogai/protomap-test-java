package com.acme.finance.cashmgmt.forecast.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultForecastReviewViews {
    private DefaultForecastReviewViews() {}

    public static DefaultForecastReviewView toDefaultForecastReviewView(DefaultForecastReview item) {
        return new DefaultForecastReviewView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getExternalRef(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getTenorDays()),
                Text.truncate(item.getSource(), 40),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultForecastReviewView> toDefaultForecastReviewViews(List<DefaultForecastReview> items) {
        List<DefaultForecastReviewView> views = new ArrayList<>();
        for (DefaultForecastReview item : items) {
            views.add(toDefaultForecastReviewView(item));
        }
        return views;
    }

    public static double sumDefaultForecastReviewView(DefaultForecastReviewView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedRetries = Integer.parseInt(view.retries());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedApprovalLimit + (double) parsedRetries + (double) parsedAttempts;
    }
}
