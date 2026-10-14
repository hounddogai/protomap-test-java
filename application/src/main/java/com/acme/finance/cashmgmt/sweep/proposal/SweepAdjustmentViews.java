package com.acme.finance.cashmgmt.sweep.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SweepAdjustmentViews {
    private SweepAdjustmentViews() {}

    public static SweepAdjustmentView toSweepAdjustmentView(SweepAdjustment item) {
        return new SweepAdjustmentView(
                Text.truncate(item.getCode(), 64),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.format(Locale.ROOT, "%.2f", item.getMaximum()),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Integer.toString(item.getVersion()),
                item.getUnit(),
                String.format(Locale.ROOT, "%.2f", item.getMinimum()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<SweepAdjustmentView> toSweepAdjustmentViews(List<SweepAdjustment> items) {
        List<SweepAdjustmentView> views = new ArrayList<>();
        for (SweepAdjustment item : items) {
            views.add(toSweepAdjustmentView(item));
        }
        return views;
    }

    public static double sumSweepAdjustmentView(SweepAdjustmentView view) {
        double parsedMargin = Double.parseDouble(view.margin());
        double parsedMaximum = Double.parseDouble(view.maximum());
        double parsedBudget = Double.parseDouble(view.budget());
        return parsedMargin + parsedMaximum + parsedBudget;
    }
}
