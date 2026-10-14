package com.acme.finance.revrec.billing.quota;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingBundleViews {
    private BillingBundleViews() {}

    public static BillingBundleView toBillingBundleView(BillingBundle item) {
        return new BillingBundleView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingBundleView> toBillingBundleViews(List<BillingBundle> items) {
        List<BillingBundleView> views = new ArrayList<>();
        for (BillingBundle item : items) {
            views.add(toBillingBundleView(item));
        }
        return views;
    }

    public static double sumBillingBundleView(BillingBundleView view) {
        double parsedMinimum = Double.parseDouble(view.minimumText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedMinimum + parsedInterestRate;
    }
}
