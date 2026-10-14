package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingOverrideViews {
    private BillingOverrideViews() {}

    public static BillingOverrideView toBillingOverrideView(BillingOverride item) {
        return new BillingOverrideView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                Integer.toString(item.getCapacity()),
                item.getInvoiceRef(),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getDescription(),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingOverrideView> toBillingOverrideViews(List<BillingOverride> items) {
        List<BillingOverrideView> views = new ArrayList<>();
        for (BillingOverride item : items) {
            views.add(toBillingOverrideView(item));
        }
        return views;
    }

    public static double sumBillingOverrideView(BillingOverrideView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedWeight = Double.parseDouble(view.weight());
        return (double) parsedCapacity + parsedMaximum + parsedWeight;
    }
}
