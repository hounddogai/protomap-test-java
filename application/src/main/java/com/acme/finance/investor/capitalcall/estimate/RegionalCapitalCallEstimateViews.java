package com.acme.finance.investor.capitalcall.estimate;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalCapitalCallEstimateViews {
    private RegionalCapitalCallEstimateViews() {}

    public static RegionalCapitalCallEstimateView toRegionalCapitalCallEstimateView(RegionalCapitalCallEstimate item) {
        return new RegionalCapitalCallEstimateView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getGlAccount(), 80),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                item.getChecksum(),
                item.getLocale(),
                Integer.toString(item.getCreatedAt()),
                item.getChannel(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalCapitalCallEstimateView> toRegionalCapitalCallEstimateViews(List<RegionalCapitalCallEstimate> items) {
        List<RegionalCapitalCallEstimateView> views = new ArrayList<>();
        for (RegionalCapitalCallEstimate item : items) {
            views.add(toRegionalCapitalCallEstimateView(item));
        }
        return views;
    }

    public static double sumRegionalCapitalCallEstimateView(RegionalCapitalCallEstimateView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCost = Double.parseDouble(view.cost());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedSequence + parsedCost + (double) parsedCreatedAt;
    }
}
