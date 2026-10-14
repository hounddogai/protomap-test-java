package com.acme.finance.spendctl.spendlimit.target;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SpendLimitDigestViews {
    private SpendLimitDigestViews() {}

    public static SpendLimitDigestView toSpendLimitDigestView(SpendLimitDigest item) {
        return new SpendLimitDigestView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getEndsAt()),
                item.getLocale(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SpendLimitDigestView> toSpendLimitDigestViews(List<SpendLimitDigest> items) {
        List<SpendLimitDigestView> views = new ArrayList<>();
        for (SpendLimitDigest item : items) {
            views.add(toSpendLimitDigestView(item));
        }
        return views;
    }

    public static double sumSpendLimitDigestView(SpendLimitDigestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedWeight = Double.parseDouble(view.weight());
        int parsedBatchSize = Integer.parseInt(view.batchSize());
        return parsedApprovalLimit + parsedWeight + (double) parsedBatchSize;
    }
}
