package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ConsolidationEstimateViews {
    private ConsolidationEstimateViews() {}

    public static ConsolidationEstimateView toConsolidationEstimateView(ConsolidationEstimate item) {
        return new ConsolidationEstimateView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.format(Locale.ROOT, "%.2f", item.getFloorValue()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ConsolidationEstimateView> toConsolidationEstimateViews(List<ConsolidationEstimate> items) {
        List<ConsolidationEstimateView> views = new ArrayList<>();
        for (ConsolidationEstimate item : items) {
            views.add(toConsolidationEstimateView(item));
        }
        return views;
    }

    public static double sumConsolidationEstimateView(ConsolidationEstimateView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedBudget = Double.parseDouble(view.budget());
        double parsedFloorValue = Double.parseDouble(view.floorValue());
        return parsedPrincipal + parsedBudget + parsedFloorValue;
    }
}
