package com.acme.finance.investor.allocation.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalAllocationItemViews {
    private RegionalAllocationItemViews() {}

    public static RegionalAllocationItemView toRegionalAllocationItemView(RegionalAllocationItem item) {
        return new RegionalAllocationItemView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRetries()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Text.truncate(item.getSource(), 64),
                String.format(Locale.ROOT, "%.2f", item.getFxRate()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                item.getReviewer(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalAllocationItemView> toRegionalAllocationItemViews(List<RegionalAllocationItem> items) {
        List<RegionalAllocationItemView> views = new ArrayList<>();
        for (RegionalAllocationItem item : items) {
            views.add(toRegionalAllocationItemView(item));
        }
        return views;
    }

    public static double sumRegionalAllocationItemView(RegionalAllocationItemView view) {
        int parsedRetries = Integer.parseInt(view.retries());
        double parsedMaximum = Double.parseDouble(view.maximumText());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return (double) parsedRetries + parsedMaximum + parsedCeiling;
    }
}
