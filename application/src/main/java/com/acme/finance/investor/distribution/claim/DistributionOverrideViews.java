package com.acme.finance.investor.distribution.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DistributionOverrideViews {
    private DistributionOverrideViews() {}

    public static DistributionOverrideView toDistributionOverrideView(DistributionOverride item) {
        return new DistributionOverrideView(
                item.getCode(),
                item.getName(),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getTimezone(), 80),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DistributionOverrideView> toDistributionOverrideViews(List<DistributionOverride> items) {
        List<DistributionOverrideView> views = new ArrayList<>();
        for (DistributionOverride item : items) {
            views.add(toDistributionOverrideView(item));
        }
        return views;
    }

    public static double sumDistributionOverrideView(DistributionOverrideView view) {
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedBudget;
    }
}
