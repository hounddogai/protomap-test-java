package com.acme.finance.cashmgmt.pool.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPoolTierViews {
    private RegionalPoolTierViews() {}

    public static RegionalPoolTierView toRegionalPoolTierView(RegionalPoolTier item) {
        return new RegionalPoolTierView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                Integer.toString(item.getDurationMinutes()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                Text.truncate(item.getNotes(), 120),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Text.truncate(item.getPhone(), 64),
                item.getOwnerId(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalPoolTierView> toRegionalPoolTierViews(List<RegionalPoolTier> items) {
        List<RegionalPoolTierView> views = new ArrayList<>();
        for (RegionalPoolTier item : items) {
            views.add(toRegionalPoolTierView(item));
        }
        return views;
    }

    public static double sumRegionalPoolTierView(RegionalPoolTierView view) {
        int parsedDurationMinutes = Integer.parseInt(view.durationMinutes());
        double parsedCost = Double.parseDouble(view.cost());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        return (double) parsedDurationMinutes + parsedCost + parsedTaxRate;
    }
}
