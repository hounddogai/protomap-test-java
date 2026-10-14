package com.acme.finance.spendctl.spendlimit.limitrule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingSpendLimitReviewViews {
    private RollingSpendLimitReviewViews() {}

    public static RollingSpendLimitReviewView toRollingSpendLimitReviewView(RollingSpendLimitReview item) {
        return new RollingSpendLimitReviewView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getBatchSize()),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Integer.toString(item.getStartsAt()),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RollingSpendLimitReviewView> toRollingSpendLimitReviewViews(List<RollingSpendLimitReview> items) {
        List<RollingSpendLimitReviewView> views = new ArrayList<>();
        for (RollingSpendLimitReview item : items) {
            views.add(toRollingSpendLimitReviewView(item));
        }
        return views;
    }

    public static double sumRollingSpendLimitReviewView(RollingSpendLimitReviewView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        int parsedSequence = Integer.parseInt(view.sequence());
        return (double) parsedPriority + (double) parsedBatchSize + (double) parsedSequence;
    }
}
