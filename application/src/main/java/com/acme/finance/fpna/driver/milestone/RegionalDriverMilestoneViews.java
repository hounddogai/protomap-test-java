package com.acme.finance.fpna.driver.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalDriverMilestoneViews {
    private RegionalDriverMilestoneViews() {}

    public static RegionalDriverMilestoneView toRegionalDriverMilestoneView(RegionalDriverMilestone item) {
        return new RegionalDriverMilestoneView(
                item.getCode(),
                item.getName(),
                item.getOwnerId(),
                item.getGlAccount(),
                Integer.toString(item.getQuantity()),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                item.getDescription(),
                Text.truncate(item.getChannel(), 64),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                item.getSummary(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalDriverMilestoneView> toRegionalDriverMilestoneViews(List<RegionalDriverMilestone> items) {
        List<RegionalDriverMilestoneView> views = new ArrayList<>();
        for (RegionalDriverMilestone item : items) {
            views.add(toRegionalDriverMilestoneView(item));
        }
        return views;
    }

    public static double sumRegionalDriverMilestoneView(RegionalDriverMilestoneView view) {
        int parsedQuantity = Integer.parseInt(view.quantity());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedBudget = Double.parseDouble(view.budget());
        return (double) parsedQuantity + parsedDiscount + parsedBudget;
    }
}
