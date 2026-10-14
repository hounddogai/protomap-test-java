package com.acme.finance.closeops.consolidation.consolidationprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationTierViews {
    private ConsolidationTierViews() {}

    public static ConsolidationTierView toConsolidationTierView(ConsolidationTier item) {
        return new ConsolidationTierView(
                item.getCode(),
                Text.truncate(item.getName(), 80),
                Integer.toString(item.getRetries()),
                Text.truncate(item.getUnit(), 64),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                Integer.toString(item.getCapacity()),
                item.getLabel(),
                Text.truncate(item.getCategory(), 120),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationTierView> toConsolidationTierViews(List<ConsolidationTier> items) {
        List<ConsolidationTierView> views = new ArrayList<>();
        for (ConsolidationTier item : items) {
            views.add(toConsolidationTierView(item));
        }
        return views;
    }

    public static double sumConsolidationTierView(ConsolidationTierView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMargin = Double.parseDouble(view.margin());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedRetries + parsedMargin + (double) parsedCapacity;
    }
}
