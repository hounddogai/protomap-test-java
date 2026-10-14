package com.acme.finance.fpna.planversion.versionallocation;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RegionalPlanVersionAllocationViews {
    private RegionalPlanVersionAllocationViews() {}

    public static RegionalPlanVersionAllocationView toRegionalPlanVersionAllocationView(RegionalPlanVersionAllocation item) {
        return new RegionalPlanVersionAllocationView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getPriority()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                Integer.toString(item.getStartsAt()),
                Integer.toString(item.getAttempts()),
                item.getTimezone(),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RegionalPlanVersionAllocationView> toRegionalPlanVersionAllocationViews(List<RegionalPlanVersionAllocation> items) {
        List<RegionalPlanVersionAllocationView> views = new ArrayList<>();
        for (RegionalPlanVersionAllocation item : items) {
            views.add(toRegionalPlanVersionAllocationView(item));
        }
        return views;
    }

    public static double sumRegionalPlanVersionAllocationView(RegionalPlanVersionAllocationView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedStartsAt = Integer.parseInt(view.startsAtText());
        return (double) parsedPriority + parsedWeight + (double) parsedStartsAt;
    }
}
