package com.acme.finance.investor.distribution.budget;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictDistributionOverrideViews {
    private StrictDistributionOverrideViews() {}

    public static StrictDistributionOverrideView toStrictDistributionOverrideView(StrictDistributionOverride item) {
        return new StrictDistributionOverrideView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                item.getContactEmail(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictDistributionOverrideView> toStrictDistributionOverrideViews(List<StrictDistributionOverride> items) {
        List<StrictDistributionOverrideView> views = new ArrayList<>();
        for (StrictDistributionOverride item : items) {
            views.add(toStrictDistributionOverrideView(item));
        }
        return views;
    }

    public static double sumStrictDistributionOverrideView(StrictDistributionOverrideView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedScore = Double.parseDouble(view.score());
        return (double) parsedQuantity + parsedScore;
    }
}
