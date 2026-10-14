package com.acme.finance.investor.distribution.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledDistributionReviewViews {
    private ScheduledDistributionReviewViews() {}

    public static ScheduledDistributionReviewView toScheduledDistributionReviewView(ScheduledDistributionReview item) {
        return new ScheduledDistributionReviewView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getGlAccount(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getGraceDays()),
                item.getPhone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledDistributionReviewView> toScheduledDistributionReviewViews(List<ScheduledDistributionReview> items) {
        List<ScheduledDistributionReviewView> views = new ArrayList<>();
        for (ScheduledDistributionReview item : items) {
            views.add(toScheduledDistributionReviewView(item));
        }
        return views;
    }

    public static double sumScheduledDistributionReviewView(ScheduledDistributionReviewView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return (double) parsedRetries + parsedExposure + (double) parsedAttempts;
    }
}
