package com.acme.finance.closeops.elimination.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledEliminationSlotViews {
    private ScheduledEliminationSlotViews() {}

    public static ScheduledEliminationSlotView toScheduledEliminationSlotView(ScheduledEliminationSlot item) {
        return new ScheduledEliminationSlotView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getLabel(), 40),
                item.getSummary(),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                item.getFiscalPeriod(),
                String.valueOf(item.isPinned()),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ScheduledEliminationSlotView> toScheduledEliminationSlotViews(List<ScheduledEliminationSlot> items) {
        List<ScheduledEliminationSlotView> views = new ArrayList<>();
        for (ScheduledEliminationSlot item : items) {
            views.add(toScheduledEliminationSlotView(item));
        }
        return views;
    }

    public static double sumScheduledEliminationSlotView(ScheduledEliminationSlotView view) {
        double parsedThreshold = Double.parseDouble(view.thresholdText());
        double parsedBudget = Double.parseDouble(view.budgetText());
        return parsedThreshold + parsedBudget;
    }
}
