package com.acme.finance.investor.commitment.forecast;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CommitmentThresholdViews {
    private CommitmentThresholdViews() {}

    public static CommitmentThresholdView toCommitmentThresholdView(CommitmentThreshold item) {
        return new CommitmentThresholdView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getPriority()),
                item.getFiscalPeriod(),
                Integer.toString(item.getExpiresAt()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CommitmentThresholdView> toCommitmentThresholdViews(List<CommitmentThreshold> items) {
        List<CommitmentThresholdView> views = new ArrayList<>();
        for (CommitmentThreshold item : items) {
            views.add(toCommitmentThresholdView(item));
        }
        return views;
    }

    public static double sumCommitmentThresholdView(CommitmentThresholdView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedMargin + (double) parsedPriority + (double) parsedExpiresAt;
    }
}
