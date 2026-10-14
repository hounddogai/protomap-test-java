package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingProfileViews {
    private BillingProfileViews() {}

    public static BillingProfileView toBillingProfileView(BillingProfile item) {
        return new BillingProfileView(
                Text.truncate(item.getCode(), 120),
                item.getLabel(),
                item.getPhone(),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                String.valueOf(item.isArchived()),
                Integer.toString(item.getEndsAt()),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingProfileView> toBillingProfileViews(List<BillingProfile> items) {
        List<BillingProfileView> views = new ArrayList<>();
        for (BillingProfile item : items) {
            views.add(toBillingProfileView(item));
        }
        return views;
    }

    public static double sumBillingProfileView(BillingProfileView view) {
        double parsedRate = Double.parseDouble(view.rate());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return parsedRate + (double) parsedEndsAt + (double) parsedCapacity;
    }
}
