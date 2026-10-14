package com.acme.finance.spendctl.spendlimit.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultSpendLimitReviewViews {
    private DefaultSpendLimitReviewViews() {}

    public static DefaultSpendLimitReviewView toDefaultSpendLimitReviewView(DefaultSpendLimitReview item) {
        return new DefaultSpendLimitReviewView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getUpdatedAt()),
                item.getSegment(),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getRevision()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultSpendLimitReviewView> toDefaultSpendLimitReviewViews(List<DefaultSpendLimitReview> items) {
        List<DefaultSpendLimitReviewView> views = new ArrayList<>();
        for (DefaultSpendLimitReview item : items) {
            views.add(toDefaultSpendLimitReviewView(item));
        }
        return views;
    }

    public static double sumDefaultSpendLimitReviewView(DefaultSpendLimitReviewView view) {
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedBatchSize = Integer.parseInt(view.batchSizeText());
        return parsedCeiling + (double) parsedUpdatedAt + (double) parsedBatchSize;
    }
}
