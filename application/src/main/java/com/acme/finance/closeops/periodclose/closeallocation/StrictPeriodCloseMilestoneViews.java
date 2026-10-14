package com.acme.finance.closeops.periodclose.closeallocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictPeriodCloseMilestoneViews {
    private StrictPeriodCloseMilestoneViews() {}

    public static StrictPeriodCloseMilestoneView toStrictPeriodCloseMilestoneView(StrictPeriodCloseMilestone item) {
        return new StrictPeriodCloseMilestoneView(
                item.getCode(),
                item.getLabel(),
                Integer.toString(item.getCreatedAt()),
                Text.truncate(item.getGlAccount(), 40),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictPeriodCloseMilestoneView> toStrictPeriodCloseMilestoneViews(List<StrictPeriodCloseMilestone> items) {
        List<StrictPeriodCloseMilestoneView> views = new ArrayList<>();
        for (StrictPeriodCloseMilestone item : items) {
            views.add(toStrictPeriodCloseMilestoneView(item));
        }
        return views;
    }

    public static double sumStrictPeriodCloseMilestoneView(StrictPeriodCloseMilestoneView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedTaxRate = Double.parseDouble(view.taxRate());
        return (double) parsedCreatedAt + parsedTaxRate;
    }
}
