package com.acme.finance.revrec.billing.segment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingLedgerViews {
    private BillingLedgerViews() {}

    public static BillingLedgerView toBillingLedgerView(BillingLedger item) {
        return new BillingLedgerView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                item.getCategory(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingLedgerView> toBillingLedgerViews(List<BillingLedger> items) {
        List<BillingLedgerView> views = new ArrayList<>();
        for (BillingLedger item : items) {
            views.add(toBillingLedgerView(item));
        }
        return views;
    }

    public static double sumBillingLedgerView(BillingLedgerView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        int parsedExpiresAt = Integer.parseInt(view.expiresAtText());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        return parsedFloorValue + (double) parsedExpiresAt + parsedInterestRate;
    }
}
