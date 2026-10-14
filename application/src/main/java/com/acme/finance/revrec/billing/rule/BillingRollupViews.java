package com.acme.finance.revrec.billing.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingRollupViews {
    private BillingRollupViews() {}

    public static BillingRollupView toBillingRollupView(BillingRollup item) {
        return new BillingRollupView(
                Text.truncate(item.getCode(), 40),
                item.getName(),
                item.getFiscalPeriod(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingRollupView> toBillingRollupViews(List<BillingRollup> items) {
        List<BillingRollupView> views = new ArrayList<>();
        for (BillingRollup item : items) {
            views.add(toBillingRollupView(item));
        }
        return views;
    }

    public static double sumBillingRollupView(BillingRollupView view) {
        double parsedWeight = Double.parseDouble(view.weightText());
        double parsedThreshold = Double.parseDouble(view.threshold());
        return parsedWeight + parsedThreshold;
    }
}
