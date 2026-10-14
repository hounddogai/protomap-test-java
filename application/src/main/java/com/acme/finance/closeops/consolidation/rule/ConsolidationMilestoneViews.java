package com.acme.finance.closeops.consolidation.rule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationMilestoneViews {
    private ConsolidationMilestoneViews() {}

    public static ConsolidationMilestoneView toConsolidationMilestoneView(ConsolidationMilestone item) {
        return new ConsolidationMilestoneView(
                item.getCode(),
                Text.truncate(item.getLabel(), 80),
                String.format(Locale.ROOT, "%.2f", item.getCost()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                Integer.toString(item.getQuantity()),
                item.getTimezone(),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationMilestoneView> toConsolidationMilestoneViews(List<ConsolidationMilestone> items) {
        List<ConsolidationMilestoneView> views = new ArrayList<>();
        for (ConsolidationMilestone item : items) {
            views.add(toConsolidationMilestoneView(item));
        }
        return views;
    }

    public static double sumConsolidationMilestoneView(ConsolidationMilestoneView view) {
        double parsedCost = Double.parseDouble(view.cost());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        int parsedQuantity = Integer.parseInt(view.quantityText());
        return parsedCost + parsedFloorValue + (double) parsedQuantity;
    }
}
