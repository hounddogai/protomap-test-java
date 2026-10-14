package com.acme.finance.spendctl.spendlimit.bundle;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultSpendLimitClaimViews {
    private DefaultSpendLimitClaimViews() {}

    public static DefaultSpendLimitClaimView toDefaultSpendLimitClaimView(DefaultSpendLimitClaim item) {
        return new DefaultSpendLimitClaimView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getTimezone(),
                Integer.toString(item.getAttempts()),
                item.getInvoiceRef(),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultSpendLimitClaimView> toDefaultSpendLimitClaimViews(List<DefaultSpendLimitClaim> items) {
        List<DefaultSpendLimitClaimView> views = new ArrayList<>();
        for (DefaultSpendLimitClaim item : items) {
            views.add(toDefaultSpendLimitClaimView(item));
        }
        return views;
    }

    public static double sumDefaultSpendLimitClaimView(DefaultSpendLimitClaimView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        int parsedAttempts = Integer.parseInt(view.attempts());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedThreshold + (double) parsedAttempts + (double) parsedCapacity;
    }
}
