package com.acme.finance.spendctl.spendlimit.limitpreference;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedSpendLimitTargetViews {
    private BatchedSpendLimitTargetViews() {}

    public static BatchedSpendLimitTargetView toBatchedSpendLimitTargetView(BatchedSpendLimitTarget item) {
        return new BatchedSpendLimitTargetView(
                Text.truncate(item.getCode(), 120),
                Text.truncate(item.getTitle(), 120),
                String.format(Locale.ROOT, "%.2f", item.getRatio()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getInvoiceRef(), 80),
                item.getCostCenter(),
                Integer.toString(item.getAttempts()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                item.getUnit(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BatchedSpendLimitTargetView> toBatchedSpendLimitTargetViews(List<BatchedSpendLimitTarget> items) {
        List<BatchedSpendLimitTargetView> views = new ArrayList<>();
        for (BatchedSpendLimitTarget item : items) {
            views.add(toBatchedSpendLimitTargetView(item));
        }
        return views;
    }

    public static double sumBatchedSpendLimitTargetView(BatchedSpendLimitTargetView view) {
        double parsedRatio = Double.parseDouble(view.ratio());
        double parsedScore = Double.parseDouble(view.score());
        int parsedAttempts = Integer.parseInt(view.attempts());
        return parsedRatio + parsedScore + (double) parsedAttempts;
    }
}
