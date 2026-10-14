package com.acme.finance.revrec.billing.slot;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingSlotViews {
    private BillingSlotViews() {}

    public static BillingSlotView toBillingSlotView(BillingSlot item) {
        return new BillingSlotView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                item.getRegion(),
                item.getLedgerCode(),
                item.getLocale(),
                item.getReviewer(),
                item.getSummary(),
                Integer.toString(item.getValueDate()),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingSlotView> toBillingSlotViews(List<BillingSlot> items) {
        List<BillingSlotView> views = new ArrayList<>();
        for (BillingSlot item : items) {
            views.add(toBillingSlotView(item));
        }
        return views;
    }

    public static double sumBillingSlotView(BillingSlotView view) {
        int parsedValueDate = Integer.parseInt(view.valueDate());
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedValueDate + (double) parsedRetries + parsedTaxRate;
    }
}
