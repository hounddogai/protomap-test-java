package com.acme.finance.revrec.billing.target;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingTargetViews {
    private BillingTargetViews() {}

    public static BillingTargetView toBillingTargetView(BillingTarget item) {
        return new BillingTargetView(
                Text.truncate(item.getCode(), 80),
                item.getLabel(),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getEntityCode(), 80),
                Text.truncate(item.getSegment(), 64),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getExternalRef(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingTargetView> toBillingTargetViews(List<BillingTarget> items) {
        List<BillingTargetView> views = new ArrayList<>();
        for (BillingTarget item : items) {
            views.add(toBillingTargetView(item));
        }
        return views;
    }

    public static double sumBillingTargetView(BillingTargetView view) {
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        double parsedRate = Double.parseDouble(view.rateText());
        double parsedFxRate = Double.parseDouble(view.fxRate());
        return (double) parsedStartsAt + parsedRate + parsedFxRate;
    }
}
