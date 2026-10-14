package com.acme.finance.revrec.billing.checkpoint;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingTierViews {
    private BillingTierViews() {}

    public static BillingTierView toBillingTierView(BillingTier item) {
        return new BillingTierView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getReviewer(),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isPinned()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingTierView> toBillingTierViews(List<BillingTier> items) {
        List<BillingTierView> views = new ArrayList<>();
        for (BillingTier item : items) {
            views.add(toBillingTierView(item));
        }
        return views;
    }

    public static double sumBillingTierView(BillingTierView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedEndsAt = Integer.parseInt(view.endsAt());
        return parsedWeight + (double) parsedEndsAt;
    }
}
