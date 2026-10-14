package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LimitBreachMilestoneViews {
    private LimitBreachMilestoneViews() {}

    public static LimitBreachMilestoneView toLimitBreachMilestoneView(LimitBreachMilestone item) {
        return new LimitBreachMilestoneView(
                item.getCode(),
                item.getLabel(),
                Text.truncate(item.getEntityCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getVersion()),
                item.getChecksum(),
                Integer.toString(item.getCapacity()),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LimitBreachMilestoneView> toLimitBreachMilestoneViews(List<LimitBreachMilestone> items) {
        List<LimitBreachMilestoneView> views = new ArrayList<>();
        for (LimitBreachMilestone item : items) {
            views.add(toLimitBreachMilestoneView(item));
        }
        return views;
    }

    public static double sumLimitBreachMilestoneView(LimitBreachMilestoneView view) {
        double parsedFloorValue = Double.parseDouble(view.floorValueText());
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedVersion = Integer.parseInt(view.version());
        return parsedFloorValue + parsedBudget + (double) parsedVersion;
    }
}
