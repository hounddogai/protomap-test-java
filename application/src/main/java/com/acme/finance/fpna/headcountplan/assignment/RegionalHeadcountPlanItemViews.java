package com.acme.finance.fpna.headcountplan.assignment;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalHeadcountPlanItemViews {
    private RegionalHeadcountPlanItemViews() {}

    public static RegionalHeadcountPlanItemView toRegionalHeadcountPlanItemView(RegionalHeadcountPlanItem item) {
        return new RegionalHeadcountPlanItemView(
                item.getCode(),
                item.getLabel(),
                item.getPhone(),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.valueOf(item.isArchived()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalHeadcountPlanItemView> toRegionalHeadcountPlanItemViews(List<RegionalHeadcountPlanItem> items) {
        List<RegionalHeadcountPlanItemView> views = new ArrayList<>();
        for (RegionalHeadcountPlanItem item : items) {
            views.add(toRegionalHeadcountPlanItemView(item));
        }
        return views;
    }

    public static double sumRegionalHeadcountPlanItemView(RegionalHeadcountPlanItemView view) {
        double parsedWeight = Double.parseDouble(view.weight());
        double parsedCost = Double.parseDouble(view.costText());
        return parsedWeight + parsedCost;
    }
}
