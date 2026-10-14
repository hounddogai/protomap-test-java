package com.acme.finance.revrec.billing.notice;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingEntryViews {
    private BillingEntryViews() {}

    public static BillingEntryView toBillingEntryView(BillingEntry item) {
        return new BillingEntryView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getUpdatedAt()),
                item.getSource(),
                item.getCounterparty(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingEntryView> toBillingEntryViews(List<BillingEntry> items) {
        List<BillingEntryView> views = new ArrayList<>();
        for (BillingEntry item : items) {
            views.add(toBillingEntryView(item));
        }
        return views;
    }

    public static double sumBillingEntryView(BillingEntryView view) {
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return parsedInterestRate + (double) parsedUpdatedAt;
    }
}
